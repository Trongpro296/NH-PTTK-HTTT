RESTMAN – ĐỀ 20 – MẪU LUYỆN 90 PHÚT

UC1: Tìm kiếm thông tin món ăn
UC2: Nhận thanh toán

TỆP TRONG THƯ MỤC
- RestMan-De20.pdf: 8 trang. Trang 1–7 đủ 5 câu; trang 8 hướng dẫn lấy dữ kiện từng câu và lịch luyện 90 phút.
- RestMan-De20.docx: Word chỉnh sửa được, ghép đủ hình.
- RestMan-De20.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- RestMan-De20.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 PNG xuất từ Visual Paradigm, cũng là ảnh trong Word/PDF.
- DeBai.pdf: trang đề gốc từ NH-PTTK.pdf, đề 20 (trang PDF 21).
- Java/src/: khung Java chia view, dao, model; getter/setter và chú thích phương thức DAO.
- RestMan-De20.sql: bảng, khóa, ràng buộc và view truy vấn nếu có.
- TruyVanMau.sql: truy vấn minh họa riêng cho hai UC.

CÁCH HỌC
Giữ tên/kiểu nhất quán từ Câu 2 → 3 → 4 → 5. Câu 3 giữ ba ô chính view–DAO–model mỗi UC; view chỉ khai báo thành phần UI. DAO tổng hợp thao tác, model có dữ liệu và phương thức cần dùng. Model phụ đi qua tham số/kết quả, thuộc tính liên quan và Câu 2. Đây là mẫu ôn tập rút gọn theo bố cục đề 19; khi thiết kế đầy đủ thì tách DAO/màn hình theo slide.

ĐIỂM CẦN GIỮ
Tìm theo tên nhưng chọn đúng lượt bằng giờ/bàn/điện thoại. Phải gộp mọi phiếu gọi của lượt ăn. In trước, nhận tiền rồi ghi đã thu một lần.
Một DatBan là một lượt ăn, có nhiều PhieuGoi nhưng tối đa một HoaDon. Hóa đơn gộp tất cả dòng gọi theo giá chốt. Xác nhận/in trước, nhận tiền rồi mới ghi đã thu.


JAVA VÀ SQL
Java là khung lớp cho Câu 4b; DAO abstract. Chưa triển khai JDBC, sự kiện UI, máy in hoặc thanh toán. UI minh họa bằng Swing; triển khai web ánh xạ sang JSP/HTML. Ô nhập ngày/giờ/số lượng là JTextField; xử lý sự kiện đổi sang LocalDate, LocalDateTime hoặc BigDecimal trước khi gọi DAO.
Biên dịch tại thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+. Tạo/chọn schema trống, chạy RestMan-De20.sql trước rồi TruyVanMau.sql. Thay các tham số mẫu bằng dữ liệu của bạn.

QUY ƯỚC RÚT GỌN
- Đề 18 dùng ca ăn 2 giờ theo cấu hình; khi lưu phải khóa bàn và kiểm tra lại khoảng giao nhau.
- Đề 20, 23, 24: một lượt DatBan có nhiều PhieuGoi nhưng tối đa một HoaDon. Xác nhận/in trước, nhận tiền rồi ghi đã thu; thống kê lọc ngayThu của hóa đơn đã thanh toán.
- Đề 21 lấy giá nhập hiện hành từ NguyenLieu do đề chỉ yêu cầu nhập số lượng; chốt giá trên DongNhap, làm tròn tổng tới đồng.
- Lượng nguyên liệu dùng BigDecimal/DECIMAL(12,3). Đề 25 thống kê theo đơn vị được chọn, không cộng lẫn kg và lít.
- Đề 22 chọn món vào combo, không thêm số lượng khi đề không yêu cầu.

Nguồn: NH-PTTK.pdf; slide Tuần 08–12; format RestMan đề 19 và các bộ rút gọn đã thống nhất. 90 phút là lịch luyện, cần tập thao tác Visual Paradigm để đạt thời gian.
