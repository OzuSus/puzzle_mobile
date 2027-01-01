# Hướng dẫn cho AI

Đọc trước khi sửa code: [docs/PROJECT_OVERVIEW.md](docs/PROJECT_OVERVIEW.md), [docs/GIT_WORKFLOW.md](docs/GIT_WORKFLOW.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/CODE_STYLE.md](docs/CODE_STYLE.md), [docs/TESTING.md](docs/TESTING.md).

- Không commit hoặc push thẳng vào `main`, `develop`. Mỗi task một nhánh, một PR vào `develop`.
- PR vào `main` chỉ được merge khi chủ dự án đồng ý rõ ràng. Không tự đổi cấu hình repo.
- Repo này chỉ dùng tài khoản GitHub **OzuSus**. Cấu hình git chỉ đặt ở mức `--local`, không sửa `--global`.
- Nhánh, commit, PR viết bằng **tiếng Anh**, mô tả PR chi tiết, **không** thêm `Co-Authored-By` hay `Generated with` của AI. Theo [docs/GIT_CONVENTIONS.md](docs/GIT_CONVENTIONS.md).
- Làm giao diện theo [docs/UI.md](docs/UI.md), [docs/THEME.md](docs/THEME.md), [docs/ICONS.md](docs/ICONS.md). Không viết cứng màu, cỡ chữ. Chữ mới phải có đủ ngôn ngữ theo [docs/I18N.md](docs/I18N.md).
- Luật chơi theo [docs/GAME_DESIGN.md](docs/GAME_DESIGN.md), hiệu năng theo [docs/PERFORMANCE.md](docs/PERFORMANCE.md). Thêm ảnh, âm thanh phải ghi nguồn trong [docs/ASSETS.md](docs/ASSETS.md).
- Logic mới phải có test. Chạy `./gradlew check assembleDebug` trước khi mở PR.
- Module `feature` không được phụ thuộc lẫn nhau. `core:engine` không được import Android.
- Không commit khóa ký, mật khẩu, token.
- Khi quy định thay đổi, cập nhật file md tương ứng trong cùng PR.
