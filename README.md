Phần 1 – Phân tích lỗi bẫy logic
Đoạn code của Junior dev có 2 lỗi nghiêm trọng về cả chuẩn RESTful lẫn logic xử lý nghiệp vụ:

Lỗi sai HTTP Method (@PostMapping thay vì @PutMapping): * Giải thích: Theo quy chuẩn thiết kế RESTful API, hành động cập nhật/thay thế toàn bộ thông tin của một tài nguyên đã tồn tại phải dùng phương thức PUT. Việc Junior dev dùng @PostMapping (thường dùng để tạo mới) với một đường dẫn có chứa ID (/products/{productId}) là sai ngữ nghĩa và đi ngược lại với tiêu chuẩn REST.

Lỗi kiểu dữ liệu trả về cứng ngắc (trả về kiểu Product):

Giải thích: Đề bài yêu cầu "Nếu productId không tồn tại... trả về thông báo lỗi". Nếu khai báo hàm trả về trực tiếp một đối tượng Product, hệ thống sẽ bắt buộc phải trả về JSON của một sản phẩm. Khi sản phẩm không tồn tại, hàm không thể trả về một thông báo dạng chuỗi văn bản (String) báo lỗi được. Để giải quyết, hàm cần trả về đối tượng ResponseEntity<?>, giúp chúng ta linh hoạt trả về Object khi thành công (Status 200 OK) hoặc trả về chuỗi thông báo lỗi khi thất bại (Status 404 Not Found).