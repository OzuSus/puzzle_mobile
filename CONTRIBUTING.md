# Đóng góp vào dự án

1. Tạo nhánh từ `develop`, mỗi nhánh một task.
2. Viết code kèm test.
3. Chạy `./gradlew check assembleDebug`.
4. Mở PR vào `develop`, điền đủ mẫu PR bằng tiếng Anh.
5. CI đạt và đã xem lại thay đổi thì mới merge.

Mỗi PR chỉ làm một việc. Nếu vượt khoảng 400 dòng code, hãy cân nhắc tách nhỏ.

**Không push thẳng vào `main` hoặc `develop`.**

## Đọc thêm
- [docs/GIT_WORKFLOW.md](docs/GIT_WORKFLOW.md): nhánh, merge, phát hành, sửa gấp
- [docs/GIT_CONVENTIONS.md](docs/GIT_CONVENTIONS.md): cách viết tên nhánh, commit, PR
- [docs/CODE_STYLE.md](docs/CODE_STYLE.md): quy tắc code
- [docs/TESTING.md](docs/TESTING.md): kiểm thử
