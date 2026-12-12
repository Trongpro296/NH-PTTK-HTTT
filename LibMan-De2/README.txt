LIBMAN - ĐỀ 2 - BÀI GIẢI MẪU ÔN TẬP
Nguồn: NH-PTTK.pdf, đề 2, trang 3. DeBai.pdf là trang đề tương ứng.

LibMan-De2.docx / LibMan-De2.pdf: 8 trang, đủ Câu 1-5 và hướng dẫn ở trang cuối.
LibMan-De2.vpp: dự án mở và sửa bằng Visual Paradigm CE 18.0.
LibMan-De2.xml: mô hình để nhập vào Visual Paradigm.
BieuDo: 8 ảnh xuất từ Visual Paradigm, trùng hình trong Word/PDF.
Java/src/libman/de2: khung model, view và DAO; mỗi lớp public một tệp. Đã biên dịch --release 8 bằng JDK 17.
LibMan-De2.sql: bảng, khóa và ràng buộc MySQL 8.0.16+, chạy trong schema trống riêng.
TruyVanMau.sql: truy vấn minh họa để đối chiếu nghiệp vụ/thống kê; sửa @tu, @den, @id theo dữ liệu kiểm tra.

Mẫu rút gọn phục vụ hai UC được hỏi, không phải mô hình toàn bộ thư viện. Câu 3 giữ ba ô chính view-DAO-model cho mỗi UC; các model phụ xuất hiện qua tham số/kết quả và ở Câu 2.
View chỉ liệt kê txt/btn/tbl/cbb; lược xử lý sự kiện. Java dùng Swing làm kiểu thành phần UI minh họa; triển khai J2EE ánh xạ sang JSP/HTML.
DAO tổng hợp thao tác theo ca, để dạng khung trừu tượng và mô tả trách nhiệm. Chưa cài đặt JDBC, xử lý giao diện hoặc in/thanh toán chạy thật.
Trang cuối nêu lấy dữ kiện ở đâu cho từng câu và lịch luyện 90 phút; thời gian này là kế hoạch luyện, chưa đo thực tế của người học.

Quy ước riêng: Một DongMuon chỉ có tối đa một DongTra; một phiếu trả có ít nhất một dòng. Trạng thái đang mượn suy ra bằng việc chưa có dòng trả. Mỗi độc giả có một thẻ trong phạm vi mẫu.
Kiểm tra chú ý: Phiếu nháp chưa ghi dữ liệu. Khi xác nhận phải kiểm tra lại chưa có dòng trả, phạt không âm và dòng thuộc đúng độc giả. Chỉ in sau khi lưu thành công.
