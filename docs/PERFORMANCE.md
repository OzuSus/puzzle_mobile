# Hiệu năng

Bàn chơi có thể vẽ 300 mảnh cùng lúc, nên hiệu năng phải tính từ đầu. Các ngưỡng dưới đây là **mục tiêu, chưa đo**. Kết quả đo ghi vào bảng cuối file.

## Mục tiêu
| Chỉ số | Mục tiêu | Đo trên |
|---|---|---|
| Thời gian một khung hình khi kéo, zoom | Dưới 16,7 ms (60 hình/giây) ở ít nhất 95% khung hình | Máy yếu, 300 mảnh |
| Mở app lần đầu | Dưới 2 giây | Máy yếu |
| Tạo ván 300 mảnh | Dưới 2 giây, có hiện tiến trình | Máy yếu |
| Bộ nhớ cho ảnh và mảnh | Dưới 100 MB | 300 mảnh |
| Dung lượng tải về | Dưới 30 MB | Google Play |

**Máy yếu** là điện thoại thật có RAM 2–3 GB. Luôn đo bằng bản release, vì bản debug chậm hơn nhiều.

## Quy tắc
**Ảnh**
- Giải mã ở kích thước cần dùng, cạnh dài tối đa 2048px. Ảnh 2048×2048 đã chiếm khoảng 16 MB bộ nhớ.
- Đọc, giải mã và cắt ảnh ngoài main thread.
- Ảnh thu nhỏ trong thư viện dùng file riêng, không tải ảnh gốc.

**Vẽ**
- Cắt sẵn hình mảnh một lần, không cắt lại mỗi khung hình.
- Không tạo đối tượng mới trong hàm vẽ.
- Chỉ vẽ mảnh nằm trong màn hình.
- Khi kéo, chỉ khối đang kéo thay đổi. Phần còn lại nên vẽ từ lớp đã lưu sẵn.
- Bóng của mảnh vẽ sẵn, không tính trong lúc kéo.

**Compose**
- Đọc vị trí thay đổi liên tục trong giai đoạn vẽ, không làm cả màn hình dựng lại.
- Bàn chơi là một vùng vẽ duy nhất, không tạo mỗi mảnh một composable.

**Luật game**
- Khi thả tay chỉ xét các mảnh kề với khối vừa thả, không xét mọi cặp mảnh.

## Cách đo
| Công cụ | Dùng để |
|---|---|
| `adb shell dumpsys gfxinfo ozu.puzzle` | Đếm khung hình chậm |
| Android Studio Profiler | Bộ nhớ, CPU |
| Macrobenchmark | Mở app, kéo thả tự động. Thêm khi có bàn chơi |
| Play Console → Android vitals | Crash, treo app của người dùng thật |

PR thay đổi cách vẽ hoặc xử lý ảnh phải ghi số đo trước và sau.

## Kết quả đo
| Ngày | Phiên bản | Máy | Mảnh | Kết quả |
|---|---|---|---|---|
| – | – | – | – | Chưa đo |
