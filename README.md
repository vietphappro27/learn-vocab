# Learn Vocab

Web học từ vựng (Spring Boot 4 + Java 21 + PostgreSQL + React/Vite/TypeScript).

## Local Development

1. Tạo file `.env` từ mẫu:

   ```bash
   cp .env.example .env
   ```

2. Khởi chạy PostgreSQL:

   ```bash
   docker compose up -d
   ```

3. Chạy Backend (mặc định profile `dev`, cổng `8080`):

   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```

4. Chạy Frontend (cổng `5173`, tự proxy `/api` sang `:8080`):
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

## Production (VPS + Docker Compose)

```bash
cp .env.example .env
# Điền POSTGRES_* mạnh và SPRING_PROFILES_ACTIVE=prod trong .env
docker compose -f docker-compose.prod.yml up -d --build
```
