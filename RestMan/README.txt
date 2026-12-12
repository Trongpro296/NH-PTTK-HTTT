RestMan - đề 19 - bản rút gọn theo GaraMan

Word/PDF: 8 trang, 7 trang bài làm và 1 trang hướng dẫn ôn tập/chuyển đề.
VPP và XML: mở/chỉnh sửa bằng Visual Paradigm CE 18.0.
BieuDo: 8 ảnh xuất từ Visual Paradigm, trùng hình trong Word.
Java/src: khung lớp model, view và DAO. Đã biên dịch --release 8 bằng JDK 17.
SQL: bảng và ràng buộc đã chạy thử MySQL trong schema kiểm tra riêng.

Câu 3b: mỗi UC giữ ba ô chính view–DAO–model. View chỉ có txt/btn/tbl/cbb và không khai báo thuộc tính dao hay phương thức tìm/lưu. Dependency hướng từ view tới DAO/model.
Câu 3a và Câu 4 giữ đúng tên thao tác của DAO/model. Các lớp phụ có thể xuất hiện qua kiểu tham số/kết quả và mô tả thao tác.
DAO tổng hợp theo ca nhằm ôn tập ngắn gọn. Đây là bản rút gọn hai UC, không phải mô hình đầy đủ của toàn hệ thống. Khi đổi chức năng theo đề khác phải đổi thực thể, thông điệp và phương thức theo hướng dẫn trang cuối.
Button/TextField/Table/ComboBox là kiểu UI trong biểu đồ. Tệp Java dùng Swing để minh họa; triển khai J2EE ánh xạ sang JSP/HTML.
Java chưa cài đặt JDBC, xử lý sự kiện, in ấn hoặc thanh toán chạy thật. 90 phút là lịch luyện dự kiến.
