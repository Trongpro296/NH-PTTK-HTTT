QLST – ĐỀ 8 – MẪU LUYỆN 90 PHÚT

UC1: Sửa thông tin mặt hàng
UC2: Đặt mua hàng trực tuyến

TỆP TRONG THƯ MỤC
- QLST-De8.pdf: bài mẫu 8 trang. Trang 1–7 đủ 5 câu; trang 8 hướng dẫn lấy dữ kiện từng câu và lịch luyện 90 phút.
- QLST-De8.docx: bản Word chỉnh sửa được, ghép đủ hình.
- QLST-De8.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- QLST-De8.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 ảnh PNG xuất từ Visual Paradigm, cũng là ảnh trong Word/PDF.
- DeBai.pdf: trang đề gốc từ NH-PTTK.pdf, đề 8 (trang PDF 9).
- Java/src/: khung lớp có package view, dao, model; getter/setter và mô tả DAO.
- QLST-De8.sql: bảng, khóa, ràng buộc và view truy vấn (nếu có).
- TruyVanMau.sql: truy vấn minh họa riêng cho hai UC.

CÁCH HỌC
Giữ cùng tên/kiểu từ Câu 2 → 3 → 4 → 5. Câu 3 giữ ba ô chính view–DAO–model cho mỗi UC; view chỉ có thành phần giao diện, DAO tổng hợp thao tác, model có dữ liệu và get/set cần dùng. Các thực thể phụ xuất hiện qua kiểu tham số/kết quả và Câu 2. Mẫu ôn tập rút gọn theo bố cục đề 10; khi cần thiết kế đầy đủ thì tách DAO/màn hình theo slide.

ĐIỂM CẦN GIỮ Ở ĐỀ NÀY
Sửa bằng UPDATE theo id hiện có, không tạo hàng mới. Giá dòng cũ giữ nguyên. Submit mới lưu đơn; khách lấy từ phiên, giỏ không rỗng và số lượng dương.
Sửa hàng phải giữ nguyên id. Một khách có nhiều đơn, mỗi đơn có ít nhất một dòng. Giỏ ở trong phiên; submit mới lưu đơn/dòng. Sửa giá danh mục không đổi donGiaBan của đơn cũ.

JAVA VÀ SQL
Java là khung lớp cho Câu 4b. DAO abstract, chưa triển khai JDBC/sự kiện giao diện/in/thanh toán. Kiểu UI trong PDF ánh xạ sang Swing trong tệp Java; triển khai web thay bằng thành phần JSP/HTML. Ô nhập ngày là JTextField, phần xử lý sự kiện chuyển chuỗi sang LocalDate trước khi gọi DAO.
Biên dịch trong thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+. Tạo schema trống, chọn schema, chạy QLST-De8.sql trước rồi TruyVanMau.sql. Thay các tham số mẫu bằng dữ liệu của bạn.
KhachHang dùng SĐT duy nhất theo quy ước mẫu. Đề 12 dùng HoaDon bán đã hoàn tất và ngayBan; đề 11 cộng số lượng dòng nhập theo ngayNhap. Dữ liệu báo cáo DTO không tạo bảng lưu riêng.

Nguồn: NH-PTTK.pdf; slide Tuần 08–12; format QLST đề 10 và GaraMan rút gọn đã thống nhất. 90 phút là lịch luyện, cần tập thao tác Visual Paradigm để đạt thời gian.
