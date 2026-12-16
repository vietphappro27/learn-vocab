export class ApiError extends Error {
  status: number
  code?: string
  errors?: Record<string, string>

  constructor(status: number, message: string, code?: string, errors?: Record<string, string>) {
    super(message)
    this.name = 'ApiError'
    this.status = status
    this.code = code
    this.errors = errors
  }
}

interface ApiSuccessEnvelope<T> {
  status: number
  message: string
  data?: T
  timestamp: string
}

interface ApiErrorResponse {
  code?: string
  message?: string
  errors?: Record<string, string>
}

export async function apiFetch<T>(path: string, init: RequestInit = {}): Promise<T> {
  const headers = new Headers(init.headers)
  if (init.body && !headers.has('Content-Type')) {
    headers.set('Content-Type', 'application/json')
  }

  const response = await fetch(`/api${path}`, {
    ...init,
    credentials: 'include',
    headers,
  })

  if (!response.ok) {
    let message = response.statusText || 'Request failed'
    let code: string | undefined
    let errors: Record<string, string> | undefined
    try {
      const data = (await response.json()) as ApiErrorResponse
      if (data.message) message = data.message
      code = data.code
      errors = data.errors
    } catch {
      // keep HTTP status text when response is not JSON
    }
    throw new ApiError(response.status, message, code, errors)
  }

  if (response.status === 204) {
    return undefined as T
  }

  const body = (await response.json()) as ApiSuccessEnvelope<T>
  return body.data as T
}
