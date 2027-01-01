# Icon

## Icon trong app
- Nguồn: **Material Symbols Rounded**, giấy phép Apache 2.0, tại <https://fonts.google.com/icons>.
- Thiết lập: weight 400, grade 0, optical size 24. Icon đang bật dùng fill 1, còn lại fill 0.
- Tải dạng Vector Drawable, đặt trong `core/designsystem/src/main/res/drawable/`.
- Đặt tên `ic_<ý nghĩa>_24.xml`: `ic_hint_24.xml`. Theo ý nghĩa trong app, không theo tên hình gốc.
- Không thêm thư viện `material-icons-extended`, vì rất lớn so với số icon cần dùng.
- Không dùng emoji thay icon, vì mỗi máy hiển thị một kiểu.

### Cách dùng
- Kích thước 24dp, vùng chạm 48dp. Dùng `IconButton` để có sẵn vùng chạm.
- Màu lấy từ theme qua `tint`, không lưu màu trong file icon.
- Icon khó hiểu phải kèm chữ. Chỉ các icon quen thuộc được đứng một mình: quay lại, menu, tạm dừng, cài đặt.
- Icon có hướng (quay lại) bật `android:autoMirrored="true"`.

### Danh sách
| File | Ý nghĩa | Symbol gốc | Giai đoạn |
|---|---|---|---|
| `ic_back_24` | Quay lại | `arrow_back` | 2 |
| `ic_menu_24` | Menu | `more_vert` | 2 |
| `ic_fit_board_24` | Xem toàn bộ bàn chơi | `fit_screen` | 2 |
| `ic_play_24`, `ic_pause_24` | Chơi, tạm dừng | `play_arrow`, `pause` | 3 |
| `ic_preview_24` | Xem ảnh mẫu | `image` | 3 |
| `ic_settings_24` | Cài đặt | `settings` | 3 |
| `ic_sound_on_24`, `ic_sound_off_24` | Âm thanh | `volume_up`, `volume_off` | 3 |
| `ic_done_24` | Đã xong | `check_circle` | 3 |
| `ic_replay_24` | Chơi lại | `replay` | 3 |
| `ic_hint_24` | Gợi ý | `lightbulb` | 4 |
| `ic_edges_24` | Chỉ hiện mảnh viền | `border_outer` | 4 |
| `ic_gather_24` | Gom mảnh | `compress` | 4 |
| `ic_favorite_24` | Yêu thích | `favorite` | 4 |
| `ic_add_photo_24` | Dùng ảnh của tôi | `add_photo_alternate` | 4 |

Chỉ thêm icon khi màn hình cần dùng. Thêm icon mới thì cập nhật bảng này.

## Icon của app
**Trạng thái:** đã có icon riêng. Chủ dự án có thể đổi thiết kế trước giai đoạn 6.

Thiết kế: một mảnh ghép màu kem trên nền xanh `#1F5FA8`, khớp bên phải màu cam `#FFB870`. Không có chữ, không giống logo của game khác.

| Lớp | Yêu cầu |
|---|---|
| Foreground | Vector 108×108dp, phần quan trọng nằm trong vòng tròn 66dp ở giữa |
| Background | Vector hoặc một màu, phủ kín 108×108dp |
| Monochrome | Hình một màu riêng, không dùng chung foreground có gradient |

File nằm ở `app/src/main/res/`: `mipmap-anydpi-v26/` cho adaptive icon, `mipmap-*dpi/` cho Android 7 (app hỗ trợ từ API 24). Khi sửa thiết kế phải cập nhật cả hai.

Kiểm tra: khung tròn, bo góc và giọt nước, icon theo theme trên Android 13 trở lên, nền sáng và tối, nhìn rõ ở 48px.

## Hình cho Google Play
| Hình | Kích thước | Định dạng |
|---|---|---|
| Icon | 512×512 px, tối đa 1 MB | PNG 32-bit |
| Feature graphic | 1024×500 px | PNG không trong suốt hoặc JPEG |
| Ảnh chụp điện thoại | 2–8 ảnh, khuyến nghị 1080×1920 px | PNG hoặc JPEG |

Kiểm tra lại yêu cầu trong Play Console khi chuẩn bị giai đoạn 6.
