1. Các thành phần trong HTTP Request và ý nghĩa các Header
    Thành phần cấu trúc của Request:
        Method (Phương thức): POST — Chỉ thị rằng client muốn gửi dữ liệu lên server để tạo mới một tài nguyên.
        URL (Đường dẫn): /api/sanpham — Địa chỉ định vị tài nguyên mục tiêu trên server.
        Headers (Tiêu đề): Các dòng siêu dữ liệu (metadata) nhằm cung cấp thông tin cấu hình cho request.
        Body (Thân request): Chuỗi định dạng JSON chứa thông tin chi tiết của sản phẩm cần tạo.
    Ý nghĩa của từng Header:
        Host: Xác định tên miền của server nhận request (api.example.com). Điều này giúp server định tuyến chính xác nếu một địa chỉ IP đang chạy nhiều tên miền khác nhau (Virtual Host).
        Content-Type: Thông báo cho server biết dữ liệu gửi trong phần Body thuộc định dạng application/json để hệ thống backend sử dụng đúng bộ phân tích cú pháp (parser).
        Authorization: Chứa chuỗi mã hóa xác thực (ở đây là Bearer Token). Header này dùng để chứng minh client có quyền hạn truy cập hợp lệ vào API.
        Content-Length: Chỉ định kích thước dung lượng của phần Body tính bằng đơn vị byte (ở đây là 47 bytes).
2. Các thành phần trong HTTP Response và ý nghĩa mã 201 Created
    Thành phần cấu trúc của Response:
        Status Line (Dòng trạng thái): Gồm phiên bản giao thức (HTTP/1.1), mã trạng thái (201) và thông điệp đi kèm (Created).
        Headers (Tiêu đề phản hồi): Các thông tin bổ sung do server trả về (như loại dữ liệu, độ dài dữ liệu).
        Body (Thân response): Dữ liệu trả về từ server, thường là thông tin của tài nguyên vừa được khởi tạo thành công kèm theo id duy nhất do hệ thống cấp ("id": 999).
    Về mã trạng thái 201 Created:
        Thuộc nhóm mã: 2xx (Success — Nhóm thông báo yêu cầu đã được tiếp nhận, hiểu và xử lý thành công).
    Ý nghĩa: Yêu cầu đã hoàn thành xuất sắc và dẫn đến việc một hoặc nhiều tài nguyên mới đã được tạo ra thành công trên server.

3. Mã trạng thái khi truy cập sản phẩm không tồn tại (ID = 999)
    Mã trạng thái trả về: 404 Not Found
    Giải thích:
        Mã lỗi này thuộc nhóm 4xx (Client Error — Lỗi phát sinh từ phía client).
        Server phản hồi mã này khi hệ thống không thể tìm thấy bất kỳ tài nguyên nào khớp với đường dẫn URL được yêu cầu (cụ thể là client gửi lệnh tìm kiếm sản phẩm có mã 999 nhưng mã này không tồn tại trong cơ sở dữ liệu).
4. Mã trạng thái thuộc nhóm 5xx khi server gặp lỗi không xác định
    Mã trạng thái trả về: 500 Internal Server Error
    Giải thích:
        Đây là mã lỗi chung nhất thuộc nhóm 5xx (Server Error — Lỗi phát sinh từ phía máy chủ).
        Được sử dụng khi hệ thống backend hoặc cơ sở dữ liệu của server gặp phải một sự cố nghiêm trọng, hoặc một ngoại lệ bất ngờ trong mã nguồn (unhandled exception) mà code chưa bắt được, khiến máy chủ không thể hoàn thành việc xử lý request từ client.
