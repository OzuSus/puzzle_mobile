# CI/CD

## CI: `.github/workflows/ci.yml`
Chạy khi mở PR vào `develop`, `main` và sau khi merge.

| Job | Kiểm tra |
|---|---|
| `build` | ktlint, Android lint, unit test, tạo APK debug |
| `branch-policy` | PR vào `main` chỉ được đến từ `release/*` hoặc `hotfix/*` |

APK debug và báo cáo được lưu trong mục Artifacts của mỗi lần chạy.

## CD: `.github/workflows/release.yml`
Chạy khi push tag `v*`, ví dụ `v1.0.0`: kiểm tra tag nằm trên `main` và khớp `versionName`, chạy test, tạo file AAB đã ký. Thiếu khóa ký thì dừng và báo lỗi.

Việc tải AAB lên Google Play làm thủ công đến giai đoạn 6.

### GitHub Secrets cần có trước lần phát hành đầu
`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`

## Bảo vệ nhánh `main` và `develop`
- Bắt buộc qua PR, hai job CI phải đạt.
- Cấm force push và xóa nhánh, áp dụng cho cả chủ repo.
- Chưa bắt buộc người khác duyệt vì dự án có một người. Khi có thêm thành viên, đặt tối thiểu 1 lượt duyệt.

GitHub miễn phí chỉ áp dụng được các luật này cho repo public. Repo private cần gói trả phí.
