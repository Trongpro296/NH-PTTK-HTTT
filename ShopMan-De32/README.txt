SHOPMAN – ĐỀ 32 – MẪU LUYỆN 90 PHÚT

UC1: Đăng ký thành viên
UC2: Nhập hàng hóa

CẬP NHẬT TỐI THIỂU
Thêm TheThanhVien(khach, ngayCap), UNIQUE(khachId); cấp thẻ điện tử trong dangKy().
Quy ước mẫu: cấp thẻ điện tử khi đăng ký, không thêm thao tác người dùng. Mỗi thẻ thuộc một khách; mỗi khách tối đa một thẻ, UNIQUE(khachId). Nhập hàng vẫn dùng NCC, phiếu và dòng nhập.
TheThanhVien là quy ước bổ sung tối thiểu cho đăng ký: ngày cấp và một FK duy nhất tới khách. Cấp thẻ trong dangKy(), giữ ba ô chính của mỗi UC.

TỆP TRONG THƯ MỤC
- ShopMan-De32.pdf và ShopMan-De32.docx: 8 trang; trang 1–7 trình bày 5 câu, trang 8 hướng dẫn lấy dữ kiện và phân bổ 90 phút.
- ShopMan-De32.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ chỉnh sửa được.
- ShopMan-De32.xml: mô hình nhập vào Visual Paradigm; BieuDo/: 8 PNG do Visual Paradigm xuất, cũng là hình trong Word/PDF.
- ShopMan-De32.sql: bảng, khóa và ràng buộc MySQL 8.0.16+; TruyVanMau.sql: truy vấn minh họa.
- Java/src/: khung Java view, dao, model; DeBai.pdf: trang đề gốc trong NH-PTTK.pdf.

CÁCH HỌC
Giữ tên, kiểu và quan hệ nhất quán từ Câu 2 đến Câu 3, 4 và 5. Câu 3 vẫn giữ ba ô chính view–DAO–model cho mỗi UC; view chỉ ghi thành phần UI. DAO tổng hợp thao tác, các thực thể hỗ trợ được xử lý trong phương thức tương ứng. Các nhóm nghiệp vụ độc lập có thể nằm riêng trong cùng biểu đồ, nhưng không còn lớp nào không có quan hệ.

JAVA VÀ SQL
Java là khung lớp, DAO abstract; chưa triển khai JDBC, xử lý sự kiện, máy in hoặc thanh toán. Tệp Java dùng Swing để minh họa thành phần UI; triển khai J2EE ánh xạ sang JSP/HTML. Đổi ô ngày/giờ/số lượng sang đúng LocalDate, LocalDateTime, BigDecimal trước khi gọi DAO.
Biên dịch từ thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
Tạo/chọn schema trống; chạy ShopMan-De32.sql rồi TruyVanMau.sql. Thay dữ liệu và tham số mẫu bằng dữ liệu phù hợp.

KIỂM TRA BẢN CẬP NHẬT
Đúng 8 trang; đã xem từng trang. VPP có 8 biểu đồ, PNG khớp hình nhúng Word/PDF. Không còn thực thể đứng riêng. Khung Java đã biên dịch và DDL/truy vấn đã chạy qua MySQL thử nghiệm.

Nguồn: NH-PTTK.pdf, đề 32; slide Tuần 08–12; giữ bố cục rút gọn cũ. 90 phút là kế hoạch luyện, cần tập thao tác Visual Paradigm.
