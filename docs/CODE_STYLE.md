# Quy tắc code

- Chỉ dùng Kotlin, theo chuẩn chính thức. `ktlint` kiểm tra trên CI, tự sửa bằng `./gradlew ktlintFormat`.
- Tên trong code bằng tiếng Anh. Comment, tài liệu và commit được dùng tiếng Việt.
- Comment giải thích **vì sao**, không lặp lại code đang làm gì.
- Ưu tiên `val`, `data class` bất biến. Tránh `!!`.
- Mặc định `internal` hoặc `private`, chỉ `public` thứ module khác cần.
- Chữ hiển thị đặt trong `strings.xml`, không viết cứng trong code.
- Màu, cỡ chữ, khoảng cách lấy từ `core:designsystem`.
- Composable hiển thị nhận `modifier: Modifier = Modifier` và không tự tạo ViewModel.
- Không đọc file hoặc giải mã ảnh trên main thread.
- Phiên bản thư viện chỉ khai báo trong `gradle/libs.versions.toml`.
