# Tổng quan dự án

File này trả lời: làm game gì, cho ai, cần những chức năng nào và làm theo thứ tự nào. Khi phạm vi thay đổi, cập nhật file này trước rồi mới viết code.

## 1. Mục tiêu
- Làm game **xếp hình (jigsaw)** cho Android: ảnh bị cắt thành nhiều mảnh, người chơi ghép lại thành ảnh hoàn chỉnh.
- Phát hành trên **Google Play** và có thu nhập từ **quảng cáo** mà không phá trải nghiệm chơi.
- Chơi được **không cần mạng** và **không cần tài khoản**.

**Người chơi hướng tới:** từ 13 tuổi trở lên, muốn thư giãn bằng điện thoại. Không nhắm tới trẻ em vì quy định quảng cáo chặt hơn nhiều.

**Dự án thành công khi:**
1. Người chơi xếp xong một ảnh mà không gặp lỗi hay mất tiến độ.
2. App được phát hành công khai trên Google Play.
3. Người chơi quay lại chơi tiếp, và quảng cáo tạo ra thu nhập.

## 2. Web mẫu: Jigidi
- Trang chủ: <https://www.jigidi.com/>
- Puzzle mẫu: [nices](https://www.jigidi.com/solve/6sj9kecz/nices/), 589 mảnh (31×19), tạo bởi Ozu
- Hướng dẫn chính thức: [How to use Jigidi](https://www.jigidi.com/a/using-jigidi/)

Chỉ tham khảo **cách chơi**. Không dùng tên, logo, ảnh, mã nguồn hoặc sao chép giao diện của Jigidi, xem [CONTENT_POLICY.md](CONTENT_POLICY.md).

### Chức năng vốn có của web mẫu
Ghi nhận ngày 01/01/2027 từ trang chơi và trang hướng dẫn của Jigidi.

| Chức năng trên Jigidi | Dự án này |
|---|---|
| Mảnh có khớp, rải khắp bàn chơi | Có |
| Phóng to, thu nhỏ, toàn màn hình | Có, bằng thao tác hai ngón tay |
| [Đổi số mảnh](https://www.jigidi.com/a/change-number-of-pieces/) | Có, chọn trước khi chơi |
| [Tự lưu tiến độ](https://www.jigidi.com/a/saving-progress/) (cần tài khoản và mạng) | Có, lưu ngay trên máy |
| Đồng hồ, tạm dừng | Có |
| [Zen mode](https://www.jigidi.com/a/zen-mode/): chơi không tính giờ | Có |
| [Đổi màu nền](https://www.jigidi.com/a/change-background-color/) | Có |
| [Chấm ở mép màn hình chỉ mảnh nằm ngoài](https://www.jigidi.com/a/missing-pieces/) | Có |
| Âm thanh bật, tắt | Có |
| Danh mục, lọc theo số mảnh, tìm kiếm | Danh mục và lọc; tìm kiếm để sau |
| [Dấu đã xong, đang chơi, yêu thích](https://www.jigidi.com/a/symbols-displayed-on-puzzles/) | Có |
| Puzzle mỗi ngày | Có, ở giai đoạn tăng trưởng |
| Tạo puzzle từ ảnh riêng | Có, ảnh chỉ nằm trên máy |
| Gói trả phí tắt quảng cáo ([Plus](https://www.jigidi.com/plus.php)) | Có thể có, mua một lần |
| Tài khoản, bình luận, theo dõi, bảng xếp hạng, đăng ảnh công khai | Không làm ở bản đầu |

### Khác biệt chính
| | Jigidi | Dự án này |
|---|---|---|
| Nền tảng | Trình duyệt | App Android |
| Lưu tiến độ | Cần tài khoản | Không cần |
| Không có mạng | Có thể mất tiến độ | Chơi và lưu bình thường |
| Số mảnh | Có puzzle trên 500 mảnh | 24–300, hợp màn hình điện thoại |

## 3. Danh sách chức năng
| Mức | Ý nghĩa |
|---|---|
| **Bắt buộc có** | Thiếu thì không chơi được, hoặc không được phép phát hành |
| **Phải có** | Thiếu thì chưa đủ tốt để ra bản 1.0 |
| **Nên có** | Tăng chất lượng rõ rệt. Có thể lùi lại nếu trễ |
| **Có thể có** | Ý tưởng cho sau khi phát hành, chỉ làm khi có nhu cầu thật |

### Bắt buộc có
| Mã | Chức năng | Giai đoạn |
|---|---|---|
| B1 | Cắt ảnh thành mảnh có khớp, số hàng và cột hợp tỷ lệ ảnh | 2 |
| B2 | Xáo trộn, kéo thả mảnh | 2 |
| B3 | Tự hút khi hai mảnh đúng vị trí ở gần nhau | 2 |
| B4 | Mảnh đã ghép di chuyển cùng nhau | 2 |
| B5 | Phóng to, thu nhỏ, di chuyển bàn chơi | 2 |
| B6 | Nhận biết hoàn thành | 2 |
| B7 | Ảnh có sẵn, có giấy phép thương mại | 3 |
| B8 | Tự lưu và chơi tiếp, kể cả khi app bị tắt | 3 |
| B9 | Chính sách riêng tư và khai báo Data safety | 6 |
| B10 | Xin đồng ý quảng cáo ở khu vực yêu cầu | 5 |

### Phải có
| Mã | Chức năng | Giai đoạn |
|---|---|---|
| P1 | Chọn số mảnh từ 24 đến 300 | 3 |
| P2 | Thư viện ảnh theo danh mục, có dấu đang chơi và đã xong | 3 |
| P3 | Xem ảnh mẫu khi đang chơi | 3 |
| P4 | Đồng hồ, tạm dừng, chế độ không tính giờ | 3 |
| P5 | Âm thanh và rung, tắt được | 3 |
| P6 | Màn hình chúc mừng, chơi lại hoặc chọn ảnh khác | 3 |
| P7 | Tiếng Anh và tiếng Việt, chế độ sáng và tối | 1–3 |
| P8 | Quảng cáo có thưởng và quảng cáo toàn màn hình sau khi xếp xong | 5 |
| P9 | Báo lỗi crash | 5 |
| P10 | Nhiều ngôn ngữ, theo đợt trong [I18N.md](I18N.md) | 6 |

### Nên có
| Mã | Chức năng | Giai đoạn |
|---|---|---|
| N1 | Ghép ảnh của người chơi, chọn bằng Photo Picker | 4 |
| N2 | Gợi ý | 4 |
| N3 | Chỉ hiện mảnh viền | 4 |
| N4 | Chỉ hướng mảnh nằm ngoài màn hình, gom mảnh về | 4 |
| N5 | Đổi màu nền bàn chơi | 4 |
| N6 | Khay chứa mảnh | 4 |
| N7 | Hướng dẫn ngắn cho lần chơi đầu | 4 |
| N8 | Đánh dấu yêu thích, lọc theo số mảnh | 4 |

### Có thể có
| Mã | Chức năng |
|---|---|
| C1 | Puzzle mỗi ngày, chuỗi ngày chơi |
| C2 | Mua một lần để tắt quảng cáo |
| C3 | Tải thêm bộ ảnh mới |
| C4 | Xoay mảnh, tăng độ khó |
| C5 | Thành tích và thống kê cá nhân |
| C6 | Chia sẻ ảnh đã hoàn thành |
| C7 | Trên 300 mảnh, tối ưu cho máy tính bảng |
| C8 | Sao lưu tiến độ, bảng xếp hạng |
| C9 | Bản iOS |

### Không làm ở bản đầu
Tài khoản, bình luận, nhắn tin, đăng ảnh công khai. Các chức năng này cần server, chi phí vận hành và kiểm duyệt nội dung.

## 4. Các giai đoạn
Giai đoạn đang làm được ghi ở [ROADMAP.md](ROADMAP.md).

| # | Giai đoạn | Chức năng | Kết quả cần đạt |
|---|---|---|---|
| 1 | Nền móng | Git, CI/CD, API 36, module | App mở được, CI đạt |
| 2 | Lõi game | B1–B6 | Xếp xong một ảnh 24 mảnh |
| 3 | MVP | B7, B8, P1–P7 | Thoát ra vào lại chơi tiếp được |
| 4 | Hoàn thiện | N1–N8 | 300 mảnh vẫn kéo mượt trên máy yếu |
| 5 | Quảng cáo | B10, P8, P9 | Quảng cáo test chạy đúng, không chen ngang lúc xếp |
| 6 | Closed test | B9, P10, trang Google Play, khóa ký | Ít nhất 12 người test liên tục 14 ngày |
| 7 | Phát hành | Bật quảng cáo thật | App công khai trên Google Play |
| 8 | Tăng trưởng | Chọn từ C1–C9 theo phản hồi | Người chơi quay lại đều |

Yêu cầu 12 người test áp dụng cho tài khoản Google Play cá nhân tạo sau 13/11/2023. Nên tìm người test từ giai đoạn 3.

## 5. Quy trình
**Từ ý tưởng đến người chơi:**
1. Chọn chức năng theo mã trong mục 3, đúng giai đoạn đang làm.
2. Chia thành task nhỏ, mỗi task một nhánh và một PR vào `develop`.
3. Viết code kèm test, CI đạt thì merge.
4. Chơi thử trên điện thoại thật, ghi lại lỗi và góp ý.
5. Hết giai đoạn: tạo `release/*`, chủ dự án duyệt PR vào `main`.

**Một giai đoạn hoàn thành khi:** đạt kết quả ở mục 4, test đạt, đã chơi thử trên máy thật và tài liệu đã cập nhật.

| Cần biết | Xem |
|---|---|
| Nhánh, PR, phát hành | [GIT_WORKFLOW.md](GIT_WORKFLOW.md) |
| Cách viết commit, PR | [GIT_CONVENTIONS.md](GIT_CONVENTIONS.md) |
| Module và cấu trúc thư mục | [ARCHITECTURE.md](ARCHITECTURE.md) |
| Kiểm thử | [TESTING.md](TESTING.md) |
| Lên Google Play | [RELEASE.md](RELEASE.md) |

## 6. Kiếm tiền
| Loại | Vị trí | Mức |
|---|---|---|
| Quảng cáo có thưởng | Người chơi tự bấm xem để nhận gợi ý | Phải có |
| Quảng cáo toàn màn hình | Sau khi xếp xong, không hiện mỗi lần | Phải có |
| Banner | Chỉ ở menu, không đặt trên bàn chơi | Nên có |
| Mua để tắt quảng cáo | Cài đặt | Có thể có |

## 7. Rủi ro chính
| Rủi ro | Cách giảm |
|---|---|
| Nhiều mảnh làm máy yếu bị giật, hết bộ nhớ | Đo trên máy thật từ giai đoạn 2, thu nhỏ ảnh trước khi cắt |
| Mảnh quá nhỏ trên điện thoại | Giới hạn 300 mảnh, hỗ trợ zoom |
| Vi phạm bản quyền ảnh | Ghi nguồn và giấy phép của từng ảnh |
| Không đủ 12 người test | Rủ 15–20 người từ sớm |
| Quảng cáo làm người chơi bỏ game | Không chen ngang, theo dõi tỷ lệ quay lại |
