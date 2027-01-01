# Hướng dẫn cho AI

Đọc trước khi sửa code: [CONTRIBUTING.md](CONTRIBUTING.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/CODE_STYLE.md](docs/CODE_STYLE.md), [docs/TESTING.md](docs/TESTING.md).

- Không commit hoặc push thẳng vào `main`, `develop`. Mỗi task một nhánh, một PR vào `develop`.
- Repo này chỉ dùng tài khoản GitHub **OzuSus**. Cấu hình git chỉ đặt ở mức `--local`, không sửa `--global`.
- Nhánh, commit, PR viết bằng **tiếng Anh**, mô tả PR chi tiết, **không** thêm `Co-Authored-By` hay `Generated with` của AI. Theo [docs/GIT_CONVENTIONS.md](docs/GIT_CONVENTIONS.md).
- Logic mới phải có test. Chạy `./gradlew check assembleDebug` trước khi mở PR.
- Module `feature` không được phụ thuộc lẫn nhau. `core:engine` không được import Android.
- Không commit khóa ký, mật khẩu, token.
- Khi quy định thay đổi, cập nhật file md tương ứng trong cùng PR.
