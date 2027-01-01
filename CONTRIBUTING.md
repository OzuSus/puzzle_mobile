# Quy trình làm việc

## Nhánh
| Nhánh | Mục đích | Tạo từ | Merge vào |
|---|---|---|---|
| `main` | Bản đã phát hành | – | – |
| `develop` | Tích hợp hằng ngày | `main` | `main`, qua nhánh `release/*` |
| `feature/<tên>` | Tính năng | `develop` | `develop` |
| `fix/<tên>` | Sửa lỗi | `develop` | `develop` |
| `docs/<tên>`, `chore/<tên>`, `ci/<tên>` | Tài liệu, công cụ, CI | `develop` | `develop` |
| `release/<x.y.z>` | Chốt bản phát hành | `develop` | `main`, rồi `develop` |
| `hotfix/<x.y.z>` | Sửa gấp bản đã phát hành | `main` | `main`, rồi `develop` |

**Không push thẳng vào `main` hoặc `develop`.**

## Các bước cho một task
1. Cập nhật `develop`, tạo nhánh mới từ đó.
2. Viết code kèm test.
3. Chạy `./gradlew check assembleDebug`.
4. Push nhánh và mở PR vào `develop`, điền đủ mẫu PR.
5. CI xanh và đã xem lại thay đổi thì mới merge.

Mỗi PR chỉ làm một việc. Nếu vượt khoảng 400 dòng code, hãy cân nhắc tách nhỏ.

## Cách merge
- Vào `develop`: **squash**, mỗi task thành một commit, rồi xóa nhánh.
- `release/*`, `hotfix/*`: **merge commit**, để `main` và `develop` giữ chung lịch sử.

## Commit và tên PR
Theo Conventional Commits: `<loại>: <mô tả ngắn>`

Loại: `feat`, `fix`, `docs`, `test`, `refactor`, `perf`, `build`, `ci`, `chore`.

Ví dụ: `feat: tự hút mảnh ghép vào đúng vị trí`
