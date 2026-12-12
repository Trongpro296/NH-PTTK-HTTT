CINEMAN – ĐỀ 16 – MẪU LUYỆN 90 PHÚT

UC1: Đăng ký thành viên
UC2: Thống kê phim theo doanh thu

CẬP NHẬT TỐI THIỂU
Thêm tham chiếu HoaDon.khach tùy chọn; không thêm lớp.
Quy ước mẫu: mã thẻ là id khách. Một khách có nhiều hóa đơn; mỗi hóa đơn gắn 0 hoặc 1 khách thành viên. Có mã thẻ hợp lệ thì lưu khachId, khách vãng lai để NULL. Doanh thu vẫn cộng giá chốt từng vé theo ngày lập hóa đơn.
HoaDon.khach là tùy chọn, phản ánh giao dịch của thành viên; thống kê phim vẫn tính cả khách vãng lai, theo ngày lập hóa đơn và giá thực thu từng vé.

TỆP TRONG THƯ MỤC
- CineMan-De16.pdf và CineMan-De16.docx: 8 trang; trang 1–7 trình bày 5 câu, trang 8 hướng dẫn lấy dữ kiện và phân bổ 90 phút.
- CineMan-De16.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ chỉnh sửa được.
- CineMan-De16.xml: mô hình nhập vào Visual Paradigm; BieuDo/: 8 PNG do Visual Paradigm xuất, cũng là hình trong Word/PDF.
- CineMan-De16.sql: bảng, khóa và ràng buộc MySQL 8.0.16+; TruyVanMau.sql: truy vấn minh họa.
- Java/src/: khung Java view, dao, model; DeBai.pdf: trang đề gốc trong NH-PTTK.pdf.

CÁCH HỌC
Giữ tên, kiểu và quan hệ nhất quán từ Câu 2 đến Câu 3, 4 và 5. Câu 3 vẫn giữ ba ô chính view–DAO–model cho mỗi UC; view chỉ ghi thành phần UI. DAO tổng hợp thao tác, các thực thể hỗ trợ được xử lý trong phương thức tương ứng. Các nhóm nghiệp vụ độc lập có thể nằm riêng trong cùng biểu đồ, nhưng không còn lớp nào không có quan hệ.

JAVA VÀ SQL
Java là khung lớp, DAO abstract; chưa triển khai JDBC, xử lý sự kiện, máy in hoặc thanh toán. Tệp Java dùng Swing để minh họa thành phần UI; triển khai J2EE ánh xạ sang JSP/HTML. Đổi ô ngày/giờ/số lượng sang đúng LocalDate, LocalDateTime, BigDecimal trước khi gọi DAO.
Biên dịch từ thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
Tạo/chọn schema trống; chạy CineMan-De16.sql rồi TruyVanMau.sql. Thay dữ liệu và tham số mẫu bằng dữ liệu phù hợp.

KIỂM TRA BẢN CẬP NHẬT
Đúng 8 trang; đã xem từng trang. VPP có 8 biểu đồ, PNG khớp hình nhúng Word/PDF. Không còn thực thể đứng riêng. Khung Java đã biên dịch và DDL/truy vấn đã chạy qua MySQL thử nghiệm.

Nguồn: NH-PTTK.pdf, đề 16; slide Tuần 08–12; giữ bố cục rút gọn cũ. 90 phút là kế hoạch luyện, cần tập thao tác Visual Paradigm.
