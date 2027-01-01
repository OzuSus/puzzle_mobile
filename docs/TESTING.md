# Kiểm thử

## Các loại test
| Loại | Vị trí | Dùng cho | Chạy | CI |
|---|---|---|---|---|
| Unit | `src/test` | Luật game, ViewModel, dữ liệu | `./gradlew test` | Có |
| Thiết bị | `src/androidTest` | Giao diện, thao tác, lưu dữ liệu | `./gradlew connectedDebugAndroidTest` | Chưa, chỉ build |
| Lint, ktlint | – | Lỗi Android, định dạng code | `./gradlew check` | Có |
| Thủ công | Máy thật | Cảm giác kéo thả, độ mượt | Danh sách bên dưới | – |

Phần lớn test nên là unit test trong `core:engine`, vì chạy nhanh và không cần thiết bị. Test thiết bị chỉ dành cho thứ bắt buộc phải có Android.

## Quy định
- Logic mới phải có unit test, gồm giá trị biên và dữ liệu sai.
- Sửa lỗi phải kèm test tái hiện lỗi đó: test thất bại trước khi sửa, đạt sau khi sửa.
- Test không phụ thuộc mạng, giờ hệ thống hoặc thứ tự chạy. Xáo trộn phải nhận seed, thời gian phải truyền từ ngoài vào.
- Không tắt, xóa hoặc nới lỏng test chỉ để CI đạt.
- Test lúc đạt lúc không là lỗi, phải sửa nguyên nhân, không chạy lại cho qua.
- Không đặt mục tiêu phần trăm coverage. Mọi luật trong [GAME_DESIGN.md](GAME_DESIGN.md) phải có test.

## Cách viết
Tên test mô tả kết quả. Nội dung chia ba phần: chuẩn bị, thực hiện, kiểm tra.

```kotlin
@Test
fun `landscape image gets more columns than rows`() {
    val grid = PuzzleGrid.forImage(imageWidth = 1200, imageHeight = 800, targetPieces = 24)

    assertEquals(PuzzleGrid(rows = 4, columns = 6), grid)
}
```

- Test thiết bị đặt tên kiểu `appOpensOnHomeScreen`, vì Android dưới API 30 không hỗ trợ tên có dấu cách.
- Tìm thành phần giao diện theo chữ lấy từ resource hoặc theo `contentDescription`, không viết cứng chữ của một ngôn ngữ.
- Dùng đối tượng giả tự viết thay cho thư viện mock khi có thể.

## Cần test gì theo chức năng
Mã chức năng xem ở [PROJECT_OVERVIEW.md](PROJECT_OVERVIEW.md).

| Mã | Trường hợp cần có |
|---|---|
| B1 Cắt mảnh | Đủ số mảnh. Khớp lồi và lõm của hai mảnh kề nhau trùng nhau. Mảnh viền có cạnh phẳng. Cùng seed cho cùng kết quả |
| B2 Xáo trộn, kéo thả | Không mảnh nào nằm ngoài vùng cho phép. Mảnh được chọn là mảnh trên cùng. Nhả tay ngoài màn hình không mất mảnh |
| B3 Tự hút | Ngay trong, đúng bằng và ngay ngoài ngưỡng. Không hút hai mảnh không kề nhau |
| B4 Gộp nhóm | Ghép hai nhóm. Một lần thả nối nhiều nhóm. Kéo nhóm giữ nguyên khoảng cách |
| B5 Zoom | Giới hạn nhỏ nhất và lớn nhất. Điểm giữa hai ngón tay không bị trôi. Ngưỡng hút đúng ở mọi mức zoom |
| B6 Hoàn thành | Chỉ báo một lần, khi mọi mảnh thuộc một nhóm |
| B8 Tự lưu | Lưu rồi mở lại giống hệt. File hỏng hoặc thiếu không làm app crash. Đọc được dữ liệu của bản cũ |
| P8 Quảng cáo | Không tải được quảng cáo vẫn chơi bình thường. Chỉ nhận thưởng khi xem xong |

## Thiết bị cần kiểm tra
| Nhóm | Cấu hình | Khi nào |
|---|---|---|
| Android thấp nhất | API 24 | Mỗi lần phát hành |
| Android mới nhất | API 36 | Mỗi lần phát hành |
| Máy yếu | RAM 2–3 GB, máy thật | Hết mỗi giai đoạn từ 2 trở đi |
| Máy thường dùng | Điện thoại của chủ dự án | Mỗi chức năng mới |
| Máy tính bảng | Từ 600dp | Trước closed test |

**Đã chạy đến nay:** 2 test thiết bị trên máy ảo Android 15 (API 35). Chưa chạy trên API 24, API 36 và máy thật.

## Kiểm tra thủ công trước khi phát hành
**Cài đặt và vòng đời**
- [ ] Cài mới và cập nhật từ bản cũ, tiến độ còn nguyên
- [ ] Xoay màn hình, chuyển app, tắt hẳn rồi mở lại khi đang chơi
- [ ] Có cuộc gọi hoặc khóa màn hình khi đang kéo mảnh

**Chơi**
- [ ] Xếp xong một ảnh ở mức ít mảnh nhất và nhiều mảnh nhất
- [ ] Kéo và zoom mượt trên máy yếu
- [ ] Chạm nhiều ngón cùng lúc không làm mất mảnh

**Giao diện**
- [ ] Chế độ sáng và tối, cỡ chữ 200%
- [ ] Mọi ngôn ngữ phát hành, màn hình nhỏ và ngang

**Mạng và quảng cáo**
- [ ] Không có mạng: chơi và lưu bình thường
- [ ] Quảng cáo không hiện khi đang xếp

## Khi gặp lỗi
Tạo GitHub Issue bằng tiếng Anh, gồm: các bước tái hiện, kết quả mong đợi, kết quả thực tế, máy và phiên bản Android, phiên bản app, ảnh hoặc video.

| Mức | Ví dụ | Xử lý |
|---|---|---|
| Nghiêm trọng | Crash, mất tiến độ | Sửa ngay, chặn phát hành |
| Cao | Không ghép được mảnh, giật nặng | Sửa trước khi phát hành |
| Trung bình | Lỗi hiển thị, sai bản dịch | Xếp vào giai đoạn hiện tại |
| Thấp | Lệch vài pixel | Sửa khi tiện |
