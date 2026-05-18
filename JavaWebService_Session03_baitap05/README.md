## 4. Câu hỏi lý thuyết: Giải thích sự khác nhau giữa PUT và PATCH

---

### Bảng so sánh bản chất giữa hai phương thức HTTP

| Tiêu chí | Phương thức PUT | Phương thức PATCH |
| :--- | :--- | :--- |
| **Mục đích chính** | Thay thế hoặc ghi đè toàn bộ tài nguyên hiện tại bằng một tài nguyên mới hoàn chỉnh. | Cập nhật một phần hoặc sửa đổi cục bộ một vài thuộc tính của tài nguyên. |
| **Yêu cầu dữ liệu gửi lên (Request Body)** | Bắt buộc phải truyền lên **đầy đủ tất cả các trường** thuộc tính của đối tượng. | Chỉ cần truyền lên **các trường thuộc tính cần thay đổi**. |
| **Hệ quả nếu thiếu trường dữ liệu** | Các thuộc tính không được truyền lên sẽ bị ghi đè thành giá trị trống (`null`) hoặc giá trị mặc định. | Các thuộc tính không được truyền lên sẽ được giữ nguyên vẹn giá trị cũ trong cơ sở dữ liệu. |
| **Tính Idempotent (Tính đồng nhất)** | **Có**. Nếu gửi cùng một request PUT nhiều lần, trạng thái tài nguyên trên server vẫn không thay đổi sau lần đầu tiên. | **Không hoàn toàn**. Tùy thuộc vào cách thiết kế logic xử lý ở backend (có thể gây ảnh hưởng phụ nếu không kiểm soát). |

---

### Áp dụng vào bài tập thiết kế hệ thống quản lý sách

> **Lựa chọn giải pháp:** Trong ngữ cảnh cụ thể của bài tập này, phương thức **PUT** là sự lựa chọn chính xác.

**Lý do chi tiết:**
* **Bám sát yêu cầu nghiệp vụ:** Đề bài đã đưa ra chỉ thị rất rõ ràng cho chức năng này là: *"Cập nhật toàn bộ thông tin sách theo id"*. 
* **Phù hợp với luồng dữ liệu:** Chức năng yêu cầu client phải gửi lên một tập hợp dữ liệu mới hoàn chỉnh để thay thế hoàn toàn trạng thái cũ của tất cả các trường thông tin bao gồm `title`, `author`, `year`, và `available` dựa trên mã `id` định danh. 
* **Đúng chuẩn kiến trúc:** Việc sử dụng `PUT` để thay thế toàn bộ thực thể sách hoàn toàn tuân thủ đúng các nguyên tắc thiết kế và chuẩn mực của kiến trúc RESTful API.