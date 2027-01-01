# Kiến trúc

## Nguyên tắc
Chia theo module Gradle để ranh giới được trình biên dịch kiểm soát, không chỉ là quy ước.

```
app/                  Điểm khởi động, điều hướng, ghép các module
core/
  engine/             Luật xếp hình, Kotlin thuần, không có Android
  designsystem/       Màu, chữ, theme, thành phần UI dùng chung
feature/
  home/               Màn hình chính
build-logic/          Cấu hình Gradle dùng chung cho các module
```

Chiều phụ thuộc: `app` → `feature:*` → `core:*`

- `feature` **không** phụ thuộc `feature` khác. Chuyển màn hình do `app` xử lý qua callback.
- `core` **không** phụ thuộc `feature` hoặc `app`.
- `core:engine` không phụ thuộc module nào và không dùng Android, nên test chạy nhanh.
- Mặc định dùng `implementation`, chỉ dùng `api` khi có lý do rõ ràng.

## Module dự kiến
Chỉ tạo khi bắt đầu có code thật, tránh module rỗng.

| Module | Nhiệm vụ | Giai đoạn |
|---|---|---|
| `feature:game` | Bàn chơi: vẽ, kéo thả, zoom | 2 |
| `core:data` | Kho ảnh, tiến độ, cài đặt | 3 |
| `feature:gallery`, `feature:settings` | Chọn ảnh, cài đặt | 3 |
| `core:ads` | AdMob, xin đồng ý quảng cáo | 5 |
| `core:analytics` | Thống kê, báo lỗi | 5 |

## Thêm module mới
1. Tạo thư mục, ví dụ `feature/game/`, kèm `build.gradle.kts`:
   ```kotlin
   plugins { id("ozu.android.feature") }
   android { namespace = "ozu.puzzle.feature.game" }
   ```
2. Thêm `include(":feature:game")` vào `settings.gradle.kts`.
3. Package phải trùng namespace. Tài nguyên đặt tiền tố theo module: `game_title`.

Plugin có sẵn: `ozu.android.application`, `ozu.android.library.compose`, `ozu.android.feature`, `ozu.jvm.library`.

## Bên trong một feature
```
feature/game/src/main/kotlin/ozu/puzzle/feature/game/
  GameScreen.kt       Giao diện, nhận state và phát sự kiện
  GameViewModel.kt    Giữ state, gọi core
  GameUiState.kt      Dữ liệu cho giao diện
```
Dữ liệu đi xuống qua state, sự kiện đi lên qua callback.
