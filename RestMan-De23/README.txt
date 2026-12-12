RESTMAN – ĐỀ 23 – MẪU LUYỆN 90 PHÚT

UC1: Tìm kiếm thông tin món ăn
UC2: Thống kê món ăn theo doanh thu

TỆP TRONG THƯ MỤC
- RestMan-De23.pdf: 8 trang. Trang 1–7 đủ 5 câu; trang 8 hướng dẫn lấy dữ kiện từng câu và lịch luyện 90 phút.
- RestMan-De23.docx: Word chỉnh sửa được, ghép đủ hình.
- RestMan-De23.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- RestMan-De23.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 PNG xuất từ Visual Paradigm, cũng là ảnh trong Word/PDF.
- DeBai.pdf: trang đề gốc từ NH-PTTK.pdf, đề 23 (trang PDF 24).
- Java/src/: khung Java chia view, dao, model; getter/setter và chú thích phương thức DAO.
- RestMan-De23.sql: bảng, khóa, ràng buộc và view truy vấn nếu có.
- TruyVanMau.sql: truy vấn minh họa riêng cho hai UC.

CÁCH HỌC
Giữ tên/kiểu nhất quán từ Câu 2 → 3 → 4 → 5. Câu 3 giữ ba ô chính view–DAO–model mỗi UC; view chỉ khai báo thành phần UI. DAO tổng hợp thao tác, model có dữ liệu và phương thức cần dùng. Model phụ đi qua tham số/kết quả, thuộc tính liên quan và Câu 2. Đây là mẫu ôn tập rút gọn theo bố cục đề 19; khi thiết kế đầy đủ thì tách DAO/màn hình theo slide.

ĐIỂM CẦN GIỮ
Lọc hóa đơn đã thu theo ngayThu, dùng giá chốt trên dòng. Ở bảng các lần gọi, DongThongKe.id mang mã hóa đơn liên quan; nhãn phân biệt từng lần gọi.
Doanh thu món chỉ lấy các lượt ăn có hóa đơn đã thu, theo ngayThu. Cộng số lượng × donGiaChot trên dòng, không dùng giá hiện hành. Hóa đơn một lượt ăn có thể gộp nhiều phiếu gọi.
DongThongKe(id, nhan, doanhThu) là DTO truy vấn, không tạo bảng. Tổng hợp dùng id món; bảng các lần gọi dùng id hóa đơn liên quan và nhãn phân biệt từng dòng gọi.

JAVA VÀ SQL
Java là khung lớp cho Câu 4b; DAO abstract. Chưa triển khai JDBC, sự kiện UI, máy in hoặc thanh toán. UI minh họa bằng Swing; triển khai web ánh xạ sang JSP/HTML. Ô nhập ngày/giờ/số lượng là JTextField; xử lý sự kiện đổi sang LocalDate, LocalDateTime hoặc BigDecimal trước khi gọi DAO.
Biên dịch tại thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+. Tạo/chọn schema trống, chạy RestMan-De23.sql trước rồi TruyVanMau.sql. Thay các tham số mẫu bằng dữ liệu của bạn.

QUY ƯỚC RÚT GỌN
- Đề 18 dùng ca ăn 2 giờ theo cấu hình; khi lưu phải khóa bàn và kiểm tra lại khoảng giao nhau.
- Đề 20, 23, 24: một lượt DatBan có nhiều PhieuGoi nhưng tối đa một HoaDon. Xác nhận/in trước, nhận tiền rồi ghi đã thu; thống kê lọc ngayThu của hóa đơn đã thanh toán.
- Đề 21 lấy giá nhập hiện hành từ NguyenLieu do đề chỉ yêu cầu nhập số lượng; chốt giá trên DongNhap, làm tròn tổng tới đồng.
- Lượng nguyên liệu dùng BigDecimal/DECIMAL(12,3). Đề 25 thống kê theo đơn vị được chọn, không cộng lẫn kg và lít.
- Đề 22 chọn món vào combo, không thêm số lượng khi đề không yêu cầu.

Nguồn: NH-PTTK.pdf; slide Tuần 08–12; format RestMan đề 19 và các bộ rút gọn đã thống nhất. 90 phút là lịch luyện, cần tập thao tác Visual Paradigm để đạt thời gian.
