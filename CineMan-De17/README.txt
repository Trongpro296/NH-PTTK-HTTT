CINEMAN – ĐỀ 17 – MẪU LUYỆN 90 PHÚT

UC1: Tìm kiếm thông tin phim
UC2: Thống kê khách hàng theo doanh thu

TỆP TRONG THƯ MỤC
- CineMan-De17.pdf: 8 trang. Trang 1–7 đủ 5 câu; trang 8 hướng dẫn lấy dữ kiện từng câu và lịch luyện 90 phút.
- CineMan-De17.docx: Word chỉnh sửa được, ghép đủ hình.
- CineMan-De17.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- CineMan-De17.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 PNG xuất từ Visual Paradigm, cũng là ảnh trong Word/PDF.
- DeBai.pdf: trang đề gốc trong NH-PTTK.pdf, đề 17 (trang PDF 18).
- Java/src/: khung Java view, dao, model; getter/setter và mô tả DAO.
- CineMan-De17.sql: bảng, khóa, ràng buộc, view truy vấn nếu có.
- TruyVanMau.sql: truy vấn minh họa riêng cho hai UC.

CÁCH HỌC
Giữ tên/kiểu nhất quán từ Câu 2 → 3 → 4 → 5. Câu 3 giữ ba ô chính view–DAO–model mỗi UC, view chỉ có thành phần UI. DAO tổng hợp thao tác, model có dữ liệu và phương thức cần dùng. Model phụ đi qua tham số/kết quả và bảng lớp ở Câu 2. Đây là mẫu ôn tập rút gọn theo bố cục đề 13; thiết kế đầy đủ thì tách DAO/màn hình theo slide.

ĐIỂM CẦN GIỮ
Nhận diện khách qua HoaDon.khach, không qua tên phim hay chuỗi mã thẻ. Lần giao dịch dùng cùng khách/kỳ với tổng hợp; không cộng trùng khi có nhiều vé.
Doanh thu cộng giá chốt từng vé qua HoaDon.khach và ngày lập hóa đơn. Khách vãng lai không có hồ sơ (khach=NULL) không gộp thành một khách giả. Mỗi lần giao dịch là một hóa đơn.
DongThongKe(id, nhan, doanhThu) là DTO kết quả, không lưu bảng. id lần lượt là mã phim/suất/hóa đơn ở đề 16, mã khách/hóa đơn ở đề 17.

JAVA VÀ SQL
Java là khung lớp cho Câu 4b; DAO abstract. Chưa triển khai JDBC, sự kiện UI, máy in hoặc thanh toán. UI minh họa bằng Swing; triển khai web ánh xạ sang JSP/HTML. Ô nhập ngày/giờ là JTextField, xử lý sự kiện chuyển sang LocalDate/LocalDateTime.
Biên dịch tại thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+. Tạo/chọn schema trống, chạy CineMan-De17.sql trước, rồi TruyVanMau.sql. Thay các tham số mẫu bằng dữ liệu của bạn.
HoaDon chỉ ghi sau thu tiền thành công. giaVe là giá thực thu chốt trên vé; báo cáo lọc ngayLap của HoaDon. Sơ đồ ghế và giá vé là cấu hình đầu vào. Mã thẻ tùy chọn; mẫu không đặt thêm quy tắc giảm giá.
Đề 15: UNIQUE(phongId,gioChieu) chỉ chống trùng đúng giờ bắt đầu; DAO còn phải khóa phòng và kiểm tra khoảng giao nhau trong giao dịch trước khi lưu.

Nguồn: NH-PTTK.pdf; slide Tuần 08–12; format CineMan đề 13 và các bộ rút gọn đã thống nhất. 90 phút là lịch luyện, cần tập thao tác Visual Paradigm để đạt thời gian.
