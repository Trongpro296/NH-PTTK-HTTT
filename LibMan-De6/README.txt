LIBMAN - ĐỀ 6 - BÀI GIẢI MẪU ÔN TẬP
Nguồn: NH-PTTK.pdf, đề 6, trang 7. DeBai.pdf là trang đề tương ứng.

LibMan-De6.docx / LibMan-De6.pdf: 8 trang, đủ Câu 1-5 và hướng dẫn ở trang cuối.
LibMan-De6.vpp: dự án mở và sửa bằng Visual Paradigm CE 18.0.
LibMan-De6.xml: mô hình để nhập vào Visual Paradigm.
BieuDo: 8 ảnh xuất từ Visual Paradigm, trùng hình trong Word/PDF.
Java/src/libman/de6: khung model, view và DAO; mỗi lớp public một tệp. Đã biên dịch --release 8 bằng JDK 17.
LibMan-De6.sql: bảng, khóa và ràng buộc MySQL 8.0.16+, chạy trong schema trống riêng.
TruyVanMau.sql: truy vấn minh họa để đối chiếu nghiệp vụ/thống kê; sửa @tu, @den, @id theo dữ liệu kiểm tra.

Mẫu rút gọn phục vụ hai UC được hỏi, không phải mô hình toàn bộ thư viện. Câu 3 giữ ba ô chính view-DAO-model cho mỗi UC; các model phụ xuất hiện qua tham số/kết quả và ở Câu 2.
View chỉ liệt kê txt/btn/tbl/cbb; lược xử lý sự kiện. Java dùng Swing làm kiểu thành phần UI minh họa; triển khai J2EE ánh xạ sang JSP/HTML.
DAO tổng hợp thao tác theo ca, để dạng khung trừu tượng và mô tả trách nhiệm. Chưa cài đặt JDBC, xử lý giao diện hoặc in/thanh toán chạy thật.
Trang cuối nêu lấy dữ kiện ở đâu cho từng câu và lịch luyện 90 phút; thời gian này là kế hoạch luyện, chưa đo thực tế của người học.

Quy ước riêng: Thống kê lượng nhập cộng soLuong của DongNhap theo NCC, lọc ngày của PhieuNhap. PhieuNhap đồng thời đóng vai trò hóa đơn nhập để mở chi tiết.
Kiểm tra chú ý: SUM soLuong, không SUM tiền. Ngày kết thúc phải bao trọn cả ngày; mỗi bước chi tiết giữ đúng NCC và kỳ thống kê.
