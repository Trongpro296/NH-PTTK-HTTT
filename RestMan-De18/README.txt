RESTMAN – ĐỀ 18 – MẪU LUYỆN 90 PHÚT

UC1: Thêm thông tin món ăn
UC2: Đặt bàn trực tuyến

CẬP NHẬT TỐI THIỂU
Tách theLoai thành LoaiMon; MonAn.loai tham chiếu loại, SQL dùng loaiId.
Tách thể loại sẵn có thành LoaiMon: mỗi món thuộc một loại; một loại có nhiều món. Bàn có nhiều lượt đặt theo thời gian. Mẫu dùng ca ăn 2 giờ và kiểm tra lại bàn trước khi lưu.
LoaiMon là danh mục có sẵn; UC Thêm món chỉ chọn loại, không thêm chức năng quản lý loại. Khi lưu đặt bàn phải khóa bàn và kiểm tra lại khoảng giao nhau.

TỆP TRONG THƯ MỤC
- RestMan-De18.pdf và RestMan-De18.docx: 8 trang; trang 1–7 trình bày 5 câu, trang 8 hướng dẫn lấy dữ kiện và phân bổ 90 phút.
- RestMan-De18.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ chỉnh sửa được.
- RestMan-De18.xml: mô hình nhập vào Visual Paradigm; BieuDo/: 8 PNG do Visual Paradigm xuất, cũng là hình trong Word/PDF.
- RestMan-De18.sql: bảng, khóa và ràng buộc MySQL 8.0.16+; TruyVanMau.sql: truy vấn minh họa.
- Java/src/: khung Java view, dao, model; DeBai.pdf: trang đề gốc trong NH-PTTK.pdf.

CÁCH HỌC
Giữ tên, kiểu và quan hệ nhất quán từ Câu 2 đến Câu 3, 4 và 5. Câu 3 vẫn giữ ba ô chính view–DAO–model cho mỗi UC; view chỉ ghi thành phần UI. DAO tổng hợp thao tác, các thực thể hỗ trợ được xử lý trong phương thức tương ứng. Các nhóm nghiệp vụ độc lập có thể nằm riêng trong cùng biểu đồ, nhưng không còn lớp nào không có quan hệ.

JAVA VÀ SQL
Java là khung lớp, DAO abstract; chưa triển khai JDBC, xử lý sự kiện, máy in hoặc thanh toán. Tệp Java dùng Swing để minh họa thành phần UI; triển khai J2EE ánh xạ sang JSP/HTML. Đổi ô ngày/giờ/số lượng sang đúng LocalDate, LocalDateTime, BigDecimal trước khi gọi DAO.
Biên dịch từ thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
Tạo/chọn schema trống; chạy RestMan-De18.sql rồi TruyVanMau.sql. Thay dữ liệu và tham số mẫu bằng dữ liệu phù hợp.

KIỂM TRA BẢN CẬP NHẬT
Đúng 8 trang; đã xem từng trang. VPP có 8 biểu đồ, PNG khớp hình nhúng Word/PDF. Không còn thực thể đứng riêng. Khung Java đã biên dịch và DDL/truy vấn đã chạy qua MySQL thử nghiệm.

Nguồn: NH-PTTK.pdf, đề 18; slide Tuần 08–12; giữ bố cục rút gọn cũ. 90 phút là kế hoạch luyện, cần tập thao tác Visual Paradigm.
