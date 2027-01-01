# Quy tắc viết commit, nhánh và PR

Quy trình nhánh và cách merge nằm ở [CONTRIBUTING.md](../CONTRIBUTING.md). File này quy định **cách viết**.

## Quy tắc chung
- Tên nhánh, commit, tên PR, mô tả PR, tag và ghi chú phát hành: **viết bằng tiếng Anh**.
- Workflow CI/CD (tên bước, thông báo, comment) và [CI_CD.md](CI_CD.md): **viết bằng tiếng Anh**.
- **Không ghi AI là tác giả.** Không thêm `Co-Authored-By: Claude`, `Generated with Claude Code` hoặc dòng tương tự ở commit và PR.
- Tác giả commit là tài khoản GitHub **OzuSus**.

## Tên nhánh
`<type>/<short-description>`: chữ thường, nối bằng dấu gạch ngang.

| Đúng | Sai |
|---|---|
| `feature/piece-snapping` | `feature/hut-manh-ghep` |
| `fix/zoom-crash-on-rotate` | `fix/bug1` |

Các loại nhánh xem ở [CONTRIBUTING.md](../CONTRIBUTING.md#nhánh).

## Commit
```
<type>: <summary>

<body: what changed and why, when the summary is not enough>
```
- `type`: `feat`, `fix`, `docs`, `test`, `refactor`, `perf`, `build`, `ci`, `chore`.
- Summary dùng động từ nguyên mẫu (`add`, `fix`, không phải `added`), tối đa 72 ký tự, không có dấu chấm cuối.
- Mỗi commit một thay đổi có ý nghĩa. Không dùng `update`, `fix bug`, `wip`.

Ví dụ:
```
feat: snap pieces to their neighbours

Pieces released within 12dp of a matching edge now lock together,
so players do not need pixel-perfect placement on small screens.
```

## Pull request
Tên PR theo cùng định dạng với commit, vì nó thành tên commit khi squash.

Mô tả phải **chi tiết**, đủ để người chưa xem code hiểu được. Điền đủ các mục trong [mẫu PR](../.github/pull_request_template.md):

| Mục | Cần viết |
|---|---|
| Summary | PR làm gì, trong 1–3 câu |
| Why | Vấn đề hoặc nhu cầu dẫn đến thay đổi |
| Changes | Từng thay đổi chính, theo module hoặc file |
| Testing | Lệnh đã chạy và kết quả, thiết bị đã thử |
| Screenshots | Ảnh trước và sau nếu đổi giao diện, không thì ghi `N/A` |
| Risks and limitations | Rủi ro, phần chưa làm hoặc chưa kiểm tra |

Chỉ ghi kết quả test đã chạy thật. Mục không áp dụng thì ghi `N/A`, không xóa.
