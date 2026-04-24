Phần 1: Phân tích 
@Query mặc định chỉ dùng cho câu lệnh SELECT.
Với câu lệnh UPDATE/DELETE, Spring Data JPA yêu cầu phải có @Modifying.
Ngoài ra cần @Transactional để đảm bảo thay đổi được commit xuống database.

Nếu thiếu hai annotation này, ứng dụng vẫn chạy nhưng dữ liệu không thay đổi.