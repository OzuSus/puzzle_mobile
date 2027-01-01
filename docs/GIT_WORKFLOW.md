# Quy trình Git và GitHub

Dự án theo **Git Flow**. Cách viết tên nhánh, commit và PR xem ở [GIT_CONVENTIONS.md](GIT_CONVENTIONS.md).

## Các nhánh
| Nhánh | Vai trò | Tạo từ | Merge vào | Cách merge |
|---|---|---|---|---|
| `main` | Bản ổn định, nhánh mặc định | – | – | – |
| `develop` | Gom các task đã xong | `main` | `main`, qua `release/*` | – |
| `feature/*` | Tính năng | `develop` | `develop` | Squash |
| `fix/*` | Sửa lỗi | `develop` | `develop` | Squash |
| `docs/*`, `chore/*`, `ci/*` | Tài liệu, công cụ, CI | `develop` | `develop` | Squash |
| `release/x.y.z` | Chốt bản phát hành | `develop` | `main` | Merge commit |
| `hotfix/x.y.z` | Sửa gấp bản đã phát hành | `main` | `main` | Merge commit |
| `chore/sync-main-x.y.z` | Đưa `main` về `develop` | `main` | `develop` | Merge commit |

`main` và `develop` được khóa: chỉ nhận code qua PR có CI đạt.

## 1. Làm một task
1. Cập nhật `develop` và tạo nhánh:
   ```
   git switch develop
   git pull --ff-only
   git switch -c feature/piece-snapping
   ```
2. Viết code kèm test, commit nhỏ và rõ ràng.
3. Kiểm tra trên máy: `./gradlew check assembleDebug`
4. Push nhánh, mở PR và **chọn base là `develop`**. GitHub chọn sẵn `main` vì đó là nhánh mặc định.
   ```
   git push -u origin feature/piece-snapping
   gh pr create --base develop
   ```
5. Chờ CI và xem lại code. Cần sửa thì push thêm vào chính nhánh đó.
6. Squash merge, rồi xóa nhánh.

Nếu GitHub báo nhánh đã cũ so với `develop`, hãy merge `develop` vào nhánh đang làm rồi push lại.

## 2. Phát hành
1. Tạo `release/x.y.z` từ `develop`.
2. Trên nhánh này chỉ tăng số phiên bản và sửa lỗi, không thêm tính năng.
3. Mở PR vào `main`. CI đạt và **chủ dự án duyệt** thì merge bằng merge commit.
4. Gắn tag `vx.y.z` trên `main` để CI build bản phát hành.
5. Đưa `main` về `develop` (mục 4).

Các bước về khóa ký và Google Play xem ở [RELEASE.md](RELEASE.md).

## 3. Sửa gấp
1. Tạo `hotfix/x.y.z` từ `main`, sửa lỗi kèm test, tăng số phiên bản.
2. Mở PR vào `main`, duyệt và merge như phát hành.
3. Gắn tag, rồi đưa `main` về `develop`.

## 4. Đưa `main` về `develop`
Làm sau **mỗi** lần merge vào `main`. Nếu bỏ qua, lần phát hành sau sẽ bị chặn vì nhánh release chưa có commit mới nhất của `main`.

1. Tạo `chore/sync-main-x.y.z` từ `main`.
2. Nếu `develop` đã có commit mới, merge `develop` vào nhánh này.
3. Mở PR vào `develop`, merge bằng **merge commit**. Không squash, vì squash làm hai nhánh mất lịch sử chung.

## Ai được merge
| PR vào | Điều kiện |
|---|---|
| `develop` | CI đạt và đã xem lại thay đổi |
| `main` | CI đạt và chủ dự án đồng ý rõ ràng cho PR đó |

## Không làm
- Push thẳng hoặc force push lên `main`, `develop`.
- Merge khi CI lỗi, hoặc tắt test để CI đạt.
- Gộp nhiều việc không liên quan vào một PR.
- Commit mật khẩu, token hoặc khóa ký.
- Đổi cấu hình repo (nhánh mặc định, luật bảo vệ) khi chủ dự án chưa đồng ý.
