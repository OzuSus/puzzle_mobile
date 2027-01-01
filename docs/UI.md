# Giao diện

Màu, chữ và khoảng cách xem ở [THEME.md](THEME.md). Icon xem ở [ICONS.md](ICONS.md).

## Nguyên tắc
1. **Bàn chơi là trung tâm.** Ảnh và mảnh ghép nổi bật nhất, nút bấm chỉ hỗ trợ.
2. **Dùng được bằng một tay.** Nút chính nằm ở nửa dưới màn hình.
3. **Thư giãn.** Ít chữ, ít thông báo, không hối thúc.
4. **Không mất công sức của người chơi.** Thao tác xóa tiến độ phải hỏi lại.

## Các màn hình
| Màn hình | Nội dung | Module | Giai đoạn |
|---|---|---|---|
| Trang chính | Ván đang chơi dở, nút chơi, vào thư viện | `feature:home` | 1, hoàn thiện ở 3 |
| Thư viện | Lưới ảnh theo danh mục, dấu đang chơi và đã xong | `feature:gallery` | 3 |
| Chọn độ khó | Xem trước ảnh, chọn số mảnh | `feature:gallery` | 3 |
| Bàn chơi | Mảnh ghép, thanh công cụ | `feature:game` | 2 |
| Hoàn thành | Ảnh đầy đủ, thời gian, chơi tiếp | `feature:game` | 3 |
| Cài đặt | Âm thanh, rung, màu nền, tính giờ, riêng tư | `feature:settings` | 3 |

```
Trang chính ─┬─ Chơi tiếp ─────────────────► Bàn chơi ──► Hoàn thành
             ├─ Thư viện ──► Chọn độ khó ──►    ▲             │
             │      ▲                                        │
             │      └──────────── Chọn ảnh khác ◄────────────┘
             └─ Cài đặt
```

## Bàn chơi
```
┌──────────────────────────┐
│ ←      12/24      ⏸   ⋮ │  Thanh trên: thoát, tiến độ, tạm dừng, menu
│                          │
│      Vùng xếp hình       │  Chiếm toàn bộ phần còn lại
│                          │
├──────────────────────────┤
│   Ảnh mẫu  Gợi ý  Viền   │  Công cụ, trong tầm ngón cái
└──────────────────────────┘
```

| Thao tác | Kết quả |
|---|---|
| Kéo một mảnh | Di chuyển mảnh hoặc nhóm đã ghép, đưa lên trên cùng |
| Kéo vùng trống | Di chuyển bàn chơi |
| Chụm hai ngón | Phóng to, thu nhỏ quanh điểm giữa hai ngón |
| Chạm hai lần vào vùng trống | Xem vừa toàn bộ bàn chơi |
| Nút Back | Lưu và thoát, không hỏi |

- Không đặt quảng cáo trên bàn chơi.
- Ngón tay che mất mảnh nhỏ, nên vùng chạm của mảnh tối thiểu 48dp dù mảnh vẽ nhỏ hơn.

## Trạng thái bắt buộc
Mỗi màn hình có dữ liệu phải xử lý đủ: **đang tải**, **trống**, **lỗi** (kèm nút thử lại), **có dữ liệu**.

## Kích thước màn hình
- Thiết kế cho chiều rộng từ 360dp, kiểm tra thêm ở 320dp.
- Lưới ảnh dùng `GridCells.Adaptive`, không cố định số cột.
- Bàn chơi hoạt động ở cả dọc và ngang. App target API 36, nên trên màn hình lớn hệ thống có thể bỏ qua việc khóa hướng xoay.
- Nội dung vẽ tràn viền, dùng `WindowInsets` để nút không bị thanh hệ thống che.

## Chuyển động
| Loại | Thời lượng |
|---|---|
| Nhấn nút, mảnh hút vào vị trí | 100–150 ms |
| Chuyển màn hình | 200–300 ms |
| Chúc mừng hoàn thành | Tối đa 2 giây, bỏ qua được |

Khi người dùng tắt hiệu ứng trong hệ thống, bỏ các chuyển động trang trí.

## Khả năng tiếp cận
- Vùng chạm tối thiểu **48×48dp**.
- Tương phản chữ tối thiểu **4,5:1**, icon và viền quan trọng **3:1**.
- Không dùng riêng màu sắc để báo trạng thái, phải kèm icon hoặc chữ.
- Icon bấm được phải có `contentDescription`. Icon trang trí để `null`.
- Không vỡ giao diện khi cỡ chữ hệ thống là 200%.

## Chữ và ngôn ngữ
- Chữ đặt trong `strings.xml` của từng module: `values/` là tiếng Anh (mặc định), `values-vi/` là tiếng Việt. Thêm chữ mới phải có cả hai.
- Đặt tên theo `<module>_<ý nghĩa>`: `game_hint_button`.
- Số lượng dùng `plurals`. Không nối chuỗi trong code, dùng tham số `%1$d`.
- Câu ngắn, thân thiện. Nút bắt đầu bằng động từ: "Chơi tiếp", không phải "OK".

## Kiểm tra trước khi mở PR có giao diện
- [ ] Chế độ sáng và tối
- [ ] Tiếng Anh và tiếng Việt
- [ ] Cỡ chữ 200%
- [ ] Màn hình 360dp và màn hình ngang
- [ ] Có `@Preview` cho trạng thái chính
- [ ] Ảnh chụp trước và sau trong mô tả PR
