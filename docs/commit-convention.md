# Git Commit Convention

Quy chuẩn viết commit message theo **Conventional Commits** (tóm lược từ [DevOps VN](https://devops.vn/posts/cach-viet-git-commit-convention-chuan-chinh-lam-code-sach-doi-lam-drama/)) giúp lịch sử Git rõ ràng, dễ tra cứu và hỗ trợ CI/CD, tạo changelog tự động.

## 1. Cấu trúc

```text
<type>(<scope>): <description>

[body - không bắt buộc]

[footer - không bắt buộc]
```

Ví dụ ngắn:

```text
feat(auth): add login with email and password
fix(ui): correct flashcard alignment on mobile
```

## 2. Các loại `type` (bắt buộc)

| Type | Ý nghĩa | Ví dụ |
|---|---|---|
| `feat` | Thêm tính năng mới | `feat(deck): add create deck endpoint` |
| `fix` | Sửa lỗi | `fix(api): handle null response on review submit` |
| `docs` | Chỉ sửa tài liệu / comment | `docs(readme): update local setup steps` |
| `style` | Format code (không đổi logic) | `style(ui): format components with eslint` |
| `refactor` | Tái cấu trúc code (không thêm feature, không fix bug) | `refactor(auth): simplify token validation` |
| `test` | Thêm hoặc sửa test | `test(review): add SM-2 scheduler unit tests` |
| `chore` | Việc lặt vặt (deps, config, scaffold...) | `chore(deps): update react-router-dom` |
| `perf` | Cải thiện hiệu năng | `perf(db): add index on user_card_progress` |
| `ci` | Sửa cấu hình CI/CD | `ci(github): add postgres service to test job` |
| `build` | Thay đổi liên quan đến build / đóng gói | `build(docker): optimize backend multi-stage image` |

## 3. Phạm vi `scope` (không bắt buộc)

Chỉ rõ module/khu vực bị ảnh hưởng để dễ lọc khi xem `git log`:

- Theo nghiệp vụ: `auth`, `deck`, `card`, `review`
- Theo tầng kỹ thuật: `ui`, `api`, `db`, `config`, `docker`, `nginx`, `ci`, `deps`
- Có thể bỏ qua `scope` nếu thay đổi ảnh hưởng toàn dự án (ví dụ: `chore: bootstrap monorepo skeleton`).

## 4. Quy tắc viết `description`

- **Ngắn gọn:** tối đa 50–72 ký tự.
- **Dạng mệnh lệnh (hiện tại):** dùng `add`, `fix`, `update`, `remove` (không dùng `added`, `fixed`, `adds`).
- **Không viết hoa chữ cái đầu** và **không chấm cuối câu**.
- **Cụ thể:** tránh các câu mơ hồ như `fix bug`, `update`, `fix stuff`.

## 5. `body` và `footer` (khi thay đổi phức tạp)

- **Body:** giải thích chi tiết *thay đổi gì* và *tại sao*, mỗi dòng tối đa 72 ký tự, nên gạch đầu dòng (`-`).
- **Footer:** liên kết issue (`Closes #123`, `Fixes #456`) hoặc cảnh báo thay đổi lớn (`BREAKING CHANGE: ...`).

Ví dụ đầy đủ:

```text
refactor(auth): shorten JWT access token expiration

- Reduce access token TTL from 24h to 1h
- Add unit tests for expired token rejection

BREAKING CHANGE: existing sessions expire after 1 hour
Closes #45
```

## 6. Nguyên tắc thực hành

- **Một commit chỉ làm một việc:** không gộp chung sửa bug và thêm tính năng mới.
- **Thống nhất ngôn ngữ:** ưu tiên tiếng Anh xuyên suốt lịch sử Git.
- **Kiểm tra trước khi commit:** luôn xem `git status` / `git diff` để tránh commit nhầm `.env` hoặc log debug.
- **Công cụ hỗ trợ (tùy chọn khi làm nhóm):** VS Code extension *Conventional Commits*, `commitizen` (`git cz`), hoặc `husky + commitlint` để chặn commit sai format.
