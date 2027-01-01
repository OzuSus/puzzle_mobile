# Quy tắc code

- Chỉ dùng Kotlin, theo chuẩn chính thức. `ktlint` kiểm tra trên CI, tự sửa bằng `./gradlew ktlintFormat`.
- Tên trong code bằng tiếng Anh. Comment và tài liệu được dùng tiếng Việt. Commit, nhánh và PR viết bằng tiếng Anh, xem [GIT_CONVENTIONS.md](GIT_CONVENTIONS.md).
- Comment giải thích **vì sao**, không lặp lại code đang làm gì.
- Ưu tiên `val`, `data class` bất biến. Tránh `!!`.
- Mặc định `internal` hoặc `private`, chỉ `public` thứ module khác cần.
- Chữ hiển thị đặt trong `strings.xml`, không viết cứng trong code, xem [I18N.md](I18N.md).
- Màu, cỡ chữ, khoảng cách lấy từ `core:designsystem`, xem [THEME.md](THEME.md).
- Composable hiển thị nhận `modifier: Modifier = Modifier` và không tự tạo ViewModel.
- Không đọc file hoặc giải mã ảnh trên main thread.
- Phiên bản thư viện chỉ khai báo trong `gradle/libs.versions.toml`.
