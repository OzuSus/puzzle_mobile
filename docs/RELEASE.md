# Phát hành

## Phiên bản
- `versionName`: `MAJOR.MINOR.PATCH`
- `versionCode`: tăng ít nhất 1 mỗi lần tải lên Google Play, không dùng lại.

## Các bước
1. Tạo `release/x.y.z` từ `develop`, tăng `versionName` và `versionCode`.
2. Làm hết danh sách kiểm tra trong [TESTING.md](TESTING.md).
3. Mở PR vào `main`, chủ dự án duyệt rồi merge bằng merge commit.
4. Gắn tag `vx.y.z` trên `main`. CI tạo file AAB.
5. Tải AAB lên Google Play, phát hành dần theo phần trăm.
6. Đưa `main` về `develop` theo [GIT_WORKFLOW.md](GIT_WORKFLOW.md).

## Khóa ký
- Không đưa lên git. Giữ ít nhất hai bản sao ở nơi an toàn.
- Bật Play App Signing để có thể đặt lại upload key nếu mất.

## Yêu cầu Google Play
- App mới phải target API 36 (từ 31/08/2026). Kiểm tra lại mỗi năm.
- Tài khoản cá nhân tạo sau 13/11/2023: closed test với ít nhất 12 người, liên tục 14 ngày.
- `applicationId` là `ozu.puzzle`, **không đổi được sau khi phát hành**. Chốt trước giai đoạn 6.
