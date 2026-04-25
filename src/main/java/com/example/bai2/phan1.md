Phần 1 – Phân tích logic
Trong Spring Data JPA, các câu lệnh UPDATE/DELETE không tự động chạy nếu chỉ dùng @Query.

Phải thêm annotation @Modifying để báo cho Spring rằng đây là câu lệnh thay đổi dữ liệu.

Ngoài ra, cần có @Transactional để đảm bảo câu lệnh được commit xuống DB.

Vì thiếu 2 annotation này, lệnh UPDATE không tác động vào DB, dù compile không báo lỗi.