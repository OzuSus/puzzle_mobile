# Luật chơi

Mô tả game hoạt động thế nào. Code trong `core:engine` phải theo file này, và mỗi luật có unit test. Các con số là giá trị ban đầu, điều chỉnh sau khi chơi thử trên máy thật rồi cập nhật lại đây.

## Một ván chơi
1. Chọn ảnh và số mảnh.
2. Ảnh được cắt, các mảnh rải ngẫu nhiên trên bàn chơi.
3. Kéo các mảnh lại gần nhau, đúng vị trí thì chúng tự dính.
4. Mọi mảnh thành một khối thì hoàn thành.

Không thua, không giới hạn thời gian hay lượt đi.

## Lưới mảnh
- Số hàng và cột chọn theo tỷ lệ ảnh để mảnh gần vuông, tối thiểu 2×2. Đã có trong `PuzzleGrid`.
- Số mảnh thật có thể lệch nhẹ so với mức chọn. Luôn hiển thị **số thật**.

| Mức | Số mảnh mục tiêu |
|---|---|
| Rất dễ | 24 |
| Dễ | 48 |
| Vừa | 96 |
| Khó | 150 |
| Rất khó | 216 |
| Chuyên gia | 300 |

## Hình mảnh
- Mỗi cạnh chung có một khớp: một bên lồi, bên kia lõm, hai đường cắt trùng khít.
- Cạnh ngoài cùng của ảnh là cạnh phẳng.
- Hướng khớp, vị trí và độ lớn thay đổi nhẹ theo **seed**. Cùng ảnh, cùng lưới, cùng seed luôn cho cùng kết quả.
- Khớp cao khoảng 20–25% cạnh mảnh, không chạm khớp của cạnh bên.

## Tọa độ
- Vị trí mảnh lưu theo **tọa độ bàn chơi**, không theo pixel màn hình. Zoom và di chuyển bàn chơi không làm đổi vị trí mảnh.
- Bàn chơi lớn hơn ảnh đã ghép để có chỗ rải mảnh.

## Xáo trộn
- Mảnh rải đều trong bàn chơi theo seed, không mảnh nào nằm ngoài.
- Không có hai mảnh kề nhau nằm sẵn trong ngưỡng hút.
- Mảnh **không xoay**. Xoay mảnh là chức năng C4, để sau.

## Kéo thả
- Chạm chọn mảnh trên cùng tại điểm đó, tính theo hình mảnh và vùng chạm tối thiểu 48dp.
- Mảnh đang kéo nằm trên cùng. Nhóm đã ghép di chuyển như một khối.
- Thả ngoài biên thì mảnh được đưa về mép trong của bàn chơi.

## Hút và gộp nhóm
- Chỉ xét khi **thả tay**, và chỉ giữa hai mảnh **kề nhau trong ảnh gốc**.
- Hút khi độ lệch so với vị trí đúng nhỏ hơn hoặc bằng ngưỡng. Ngưỡng là giá trị nhỏ hơn giữa 25% cạnh mảnh và 24dp trên màn hình.
- Khối vừa thả dịch tới khối đứng yên. Ngưỡng và hướng dịch không phụ thuộc thứ tự mảnh.
- Một lần thả có thể nối nhiều khối. Sau khi nối, xét lại đến khi không còn khối nào nối được.
- Đã ghép thì không tách ra.
- Khối có thể ghép ở bất kỳ đâu, không cần đặt đúng chỗ trên bàn chơi.

## Hoàn thành
- Khi chỉ còn một khối chứa mọi mảnh, báo hoàn thành đúng một lần.
- Tiến độ = `(số mảnh − số khối) / (số mảnh − 1)`. Lúc đầu là 0%, khi xong là 100%.

## Thời gian
- Chạy từ lần kéo đầu tiên. Dừng khi tạm dừng, thoát hoặc app xuống nền.
- Chế độ không tính giờ: không hiện và không lưu thời gian.

## Gợi ý
- Làm nổi bật hai mảnh kề nhau chưa ghép, không tự ghép thay người chơi.
- Ưu tiên khối lớn nhất. Xem ảnh mẫu luôn miễn phí.

## Lưu ván
- Lưu sau mỗi lần thả và khi app xuống nền.
- Nội dung: phiên bản dữ liệu, mã ảnh, lưới, seed, vị trí và thành phần từng khối, thời gian. **Không** lưu hình mảnh, vì tạo lại được từ seed.
- Ghi vào file tạm rồi mới thay file cũ, để không hỏng dữ liệu khi app bị tắt giữa chừng.
- Dữ liệu hỏng thì báo và cho chơi lại từ đầu, không crash.
- Đổi thuật toán cắt mảnh phải tăng phiên bản dữ liệu và vẫn mở được ván cũ.
