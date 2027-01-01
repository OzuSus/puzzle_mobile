# Cài đặt môi trường

## Cần có
| Công cụ | Phiên bản |
|---|---|
| Android Studio | Narwhal 3 Feature Drop trở lên |
| JDK | 17, có sẵn trong Android Studio |
| Android SDK | Platform 36. Gradle tự tải nếu đã chấp nhận giấy phép |
| Git | Nên từ 2.46 |
| GitHub CLI (`gh`) | Bản mới, để mở PR |

Gradle không cần cài, `gradlew` tự tải đúng phiên bản.

## Lần đầu
1. Tải code và chuyển sang `develop`:
   ```
   git clone https://github.com/OzuSus/puzzle_mobile.git
   cd puzzle_mobile
   git switch develop
   ```
2. Mở thư mục bằng Android Studio, chờ đồng bộ Gradle. File `local.properties` được tạo tự động và không commit.
3. Kiểm tra máy đã sẵn sàng:
   ```
   ./gradlew check assembleDebug
   ```
4. Chọn điện thoại hoặc máy ảo rồi bấm **Run**.

Trên PowerShell, dùng `.\gradlew` thay cho `./gradlew`.

## Dùng tài khoản GitHub riêng cho project này
Nếu máy đang dùng tài khoản khác cho việc khác, chỉ cấu hình ở mức `--local`:
```
git config --local user.name "<tên>"
git config --local user.email "<email đã thêm vào GitHub>"
git config --local credential.https://github.com.username <tài khoản>
```
Không sửa `--global` cho project này. Kiểm tra tài khoản trước khi push: `gh api user --jq .login`

## Chạy trên điện thoại thật
1. Vào **Cài đặt → Giới thiệu điện thoại**, chạm 7 lần vào **Số bản dựng**.
2. Trong **Tùy chọn nhà phát triển**, bật **Gỡ lỗi USB**.
3. Cắm cáp, đồng ý trên điện thoại, chọn máy trong Android Studio.

## Lệnh thường dùng
| Lệnh | Việc |
|---|---|
| `./gradlew check` | ktlint, lint, unit test |
| `./gradlew ktlintFormat` | Tự sửa định dạng |
| `./gradlew :core:engine:test` | Chỉ test luật game |
| `./gradlew installDebug` | Cài bản debug |
| `./gradlew connectedDebugAndroidTest` | Test trên thiết bị đang kết nối |

## Lỗi thường gặp
| Lỗi | Cách xử lý |
|---|---|
| Android Studio báo không hỗ trợ phiên bản AGP | Cập nhật Android Studio |
| `SDK location not found` | Mở project bằng Android Studio một lần, hoặc đặt biến `ANDROID_HOME` |
| Giấy phép SDK chưa chấp nhận | Android Studio → SDK Manager, cài Platform 36 |
| ktlint báo lỗi | `./gradlew ktlintFormat` |
| Push báo không có quyền | Đang dùng sai tài khoản GitHub, xem mục trên |
