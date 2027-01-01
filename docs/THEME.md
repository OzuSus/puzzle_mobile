# Theme

Code nằm ở `core/designsystem`. Mọi màn hình bọc trong `PuzzleTheme` và lấy giá trị qua `MaterialTheme`. **Không viết mã màu hoặc cỡ chữ trực tiếp trong `feature`.**

## Trạng thái
Màu, chữ, khoảng cách và bo góc đã có trong code. Nền bàn chơi người chơi tự chọn sẽ thêm cùng chức năng N5 (giai đoạn 4).

| File | Nội dung |
|---|---|
| `PuzzleColors.kt` | Màu sáng và tối |
| `PuzzleTypography.kt` | Chữ, `withTabularNumbers()` cho đồng hồ |
| `PuzzleShapes.kt` | Bo góc |
| `PuzzleSpacing.kt` | Khoảng cách |

## Cảm giác
Nền giấy ấm, màu xanh dương làm điểm nhấn, cam đất cho phần thưởng. Nền trung tính để không lấn át ảnh ghép.

## Màu
| Vai trò | Sáng | Tối | Dùng cho |
|---|---|---|---|
| `primary` | `#1F5FA8` | `#A6C8FF` | Nút chính, điểm nhấn |
| `onPrimary` | `#FFFFFF` | `#00315F` | Chữ trên `primary` |
| `primaryContainer` | `#D5E3FF` | `#00477F` | Thẻ ván đang chơi |
| `onPrimaryContainer` | `#001C3A` | `#D5E3FF` | Chữ trên đó |
| `secondary` | `#54606F` | `#BCC7DB` | Nút phụ |
| `onSecondary` | `#FFFFFF` | `#263141` | Chữ trên `secondary` |
| `secondaryContainer` | `#D8E3F8` | `#3C4858` | Mục đang chọn |
| `onSecondaryContainer` | `#101C2B` | `#D8E3F8` | Chữ trên đó |
| `tertiary` | `#8A5100` | `#FFB870` | Gợi ý, phần thưởng |
| `onTertiary` | `#FFFFFF` | `#4A2800` | Chữ trên `tertiary` |
| `tertiaryContainer` | `#FFDCBE` | `#693C00` | Thẻ phần thưởng |
| `onTertiaryContainer` | `#2C1600` | `#FFDCBE` | Chữ trên đó |
| `background` | `#F7F4EC` | `#15171A` | Nền màn hình |
| `onBackground` | `#1D1B16` | `#E6E2D9` | Chữ chính |
| `surface` | `#FFFBF3` | `#1D2024` | Thẻ, hộp thoại |
| `onSurface` | `#1D1B16` | `#E6E2D9` | Chữ trên `surface` |
| `surfaceVariant` | `#E8E3D8` | `#45464A` | Nền phụ, ô trống |
| `onSurfaceVariant` | `#4A473F` | `#CCC6BA` | Chữ phụ |
| `outline` | `#7B776E` | `#8F918F` | Viền. Không dùng cho chữ |
| `error` | `#BA1A1A` | `#FFB4AB` | Lỗi, xóa |
| `onError` | `#FFFFFF` | `#690005` | Chữ trên `error` |

Code còn khai báo thêm các màu phụ của Material 3 (`surfaceContainer*`, `inverse*`, `errorContainer`...) cùng tông với bảng trên.

`PuzzleColorsTest` tự kiểm tra chữ đạt tương phản từ 4,5:1 và không màu nào còn là mặc định của Material 3.

Không dùng màu động theo hình nền (Material You), để app có nhận diện thống nhất.

### Nền bàn chơi
Người chơi tự chọn, không phụ thuộc chế độ sáng tối, vì ảnh tối cần nền sáng và ngược lại.

| Tên | Màu |
|---|---|
| Giấy (mặc định) | `#E9E3D3` |
| Trắng | `#FAFAFA` |
| Xám | `#8C8F94` |
| Xanh rêu | `#3F5147` |
| Than | `#24262A` |

## Chữ
Dùng font hệ thống, hỗ trợ đủ dấu tiếng Việt và không tăng dung lượng app.

| Kiểu | Cỡ / dòng (sp) | Độ đậm | Dùng cho |
|---|---|---|---|
| `displaySmall` | 36 / 44 | 400 | Tên game |
| `headlineSmall` | 24 / 32 | 600 | Tiêu đề màn hình |
| `titleMedium` | 16 / 24 | 600 | Tên ảnh, tiêu đề thẻ |
| `bodyLarge` | 16 / 24 | 400 | Nội dung |
| `bodyMedium` | 14 / 20 | 400 | Nội dung phụ |
| `labelLarge` | 14 / 20 | 600 | Nút |

Đồng hồ dùng chữ số đều nhau (`tnum`) để không bị nhảy.

## Khoảng cách
Bội số của 4dp, lấy từ `PuzzleSpacing`:

| `xxs` | `xs` | `sm` | `md` | `lg` | `xl` | `xxl` |
|---|---|---|---|---|---|---|
| 4 | 8 | 12 | 16 | 24 | 32 | 48 |

Lề màn hình 16dp, khoảng cách giữa các phần 24dp.

## Bo góc và độ nổi
| Thành phần | Bo góc | Độ nổi |
|---|---|---|
| Nút | Tròn hết | 0 |
| Thẻ ảnh | 16dp | 1dp |
| Hộp thoại | 24dp | 6dp |
| Mảnh ghép | Theo hình mảnh | Bóng nhẹ, đậm hơn khi đang kéo |

## Thêm hoặc đổi giá trị
1. Sửa bảng này và `core/designsystem` trong cùng một PR.
2. Chạy `./gradlew :core:designsystem:test` để kiểm tra tương phản.
3. Kèm ảnh chụp trước và sau.
