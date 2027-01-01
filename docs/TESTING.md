# Kiểm thử

| Loại | Vị trí | Dùng cho | Chạy |
|---|---|---|---|
| Unit | `src/test` | Luật game, ViewModel, dữ liệu | `./gradlew test` |
| Thiết bị | `src/androidTest` | Giao diện, thao tác | `./gradlew connectedDebugAndroidTest` |
| Thủ công | Máy thật | Cảm giác kéo thả, độ mượt | Danh sách bên dưới |

## Quy định
- Logic mới phải có unit test, gồm cả giá trị biên và dữ liệu sai.
- Sửa lỗi phải kèm test tái hiện lỗi đó.
- Tên test mô tả kết quả: `` `piece count equals rows times columns` ``
- Test không phụ thuộc mạng, giờ hệ thống hoặc thứ tự chạy. Xáo trộn mảnh phải nhận seed cố định.
- Không tắt hoặc xóa test chỉ để CI xanh.

Test thiết bị hiện chạy trên máy lập trình viên, chưa chạy trên CI.

## Kiểm tra thủ công trước khi phát hành
- [ ] Cài mới và cập nhật từ bản cũ
- [ ] Xoay màn hình, chuyển app, tắt hẳn rồi mở lại
- [ ] Chế độ sáng và tối, cỡ chữ lớn
- [ ] Không có mạng
- [ ] Máy yếu và màn hình nhỏ
