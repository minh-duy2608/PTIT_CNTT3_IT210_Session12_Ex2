Phần 1 – Phân tích

trong Spring Boot, khi thêm các thư viện thuộc hệ sinh thái Spring, chúng ta thường không cần ghi rõ số phiên bản (version)  vì: 

Spring Boot sử dụng Dependency Management Plugin và Spring Boot BOM (Bill of Materials). BOM này định nghĩa sẵn phiên bản ổn định, tương thích cho toàn bộ các thư viện trong hệ sinh thái Spring.

Khi bạn thêm dependency mà không chỉ định version, Gradle/Maven sẽ tự động lấy phiên bản từ BOM.

Ưu điểm:  Giảm rủi ro xung đột phiên  bản, d ễ nâng cấp chỉ cần đổi version của Spring Boot, toàn bộ dependency sẽ đồng bộ  theo, c ode gọn gàng, không phải quản lý thủ công từng version.