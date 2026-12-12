SHOPMAN – ĐỀ 33 – MẪU LUYỆN 90 PHÚT

UC1: Thêm thông tin mặt hàng
UC2: Đặt mua hàng trực tuyến

TỆP TRONG THƯ MỤC
- ShopMan-De33.pdf: bài mẫu 8 trang. Trang 1–7 đủ 5 câu; trang 8 hướng dẫn lấy dữ kiện từng câu và lịch luyện 90 phút.
- ShopMan-De33.docx: bản Word chỉnh sửa được, ghép đủ hình.
- ShopMan-De33.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- ShopMan-De33.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 ảnh PNG xuất từ Visual Paradigm, cũng là ảnh trong Word/PDF.
- DeBai.pdf: trang đề gốc từ NH-PTTK.pdf, đề 33 (trang PDF 34).
- Java/src/: khung lớp có package view, dao, model; getter/setter và mô tả DAO.
- ShopMan-De33.sql: bảng, khóa, ràng buộc và view truy vấn (nếu có).
- TruyVanMau.sql: truy vấn minh họa riêng cho hai UC.

CÁCH HỌC
Giữ cùng tên/kiểu từ Câu 2 → 3 → 4 → 5. Câu 3 giữ ba ô chính view–DAO–model cho mỗi UC; view chỉ có thành phần giao diện, DAO tổng hợp thao tác, model có dữ liệu và get/set cần dùng. Các thực thể phụ xuất hiện qua kiểu tham số/kết quả và Câu 2. Mẫu ôn tập rút gọn theo bố cục đề 34; khi cần thiết kế đầy đủ thì tách DAO/màn hình theo slide.

ĐIỂM CẦN GIỮ Ở ĐỀ NÀY
Thêm mới khác sửa hàng. Submit mới lưu đơn; khách lấy từ phiên, số lượng dương, giỏ không rỗng, giá bán do hệ thống chốt. Trùng hàng thì gộp thành một dòng.
Một khách có nhiều đơn; một đơn gồm ít nhất một dòng. Giỏ là danh sách DongDon trong phiên, chưa lưu đơn đến khi submit. donGiaBan là giá chốt riêng; tên hàng không phải khóa duy nhất.

JAVA VÀ SQL
Java là khung lớp cho Câu 4b. DAO abstract, chưa triển khai JDBC/sự kiện giao diện/in/thanh toán. Kiểu UI trong PDF ánh xạ sang Swing trong tệp Java; triển khai web thay bằng thành phần JSP/HTML. Ô nhập ngày là JTextField, phần xử lý sự kiện chuyển chuỗi sang LocalDate trước khi gọi DAO.
Biên dịch trong thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+. Tạo schema trống, chọn schema, chạy ShopMan-De33.sql trước rồi TruyVanMau.sql. Thay các tham số mẫu bằng dữ liệu của bạn.
KhachHang dùng SĐT duy nhất theo quy ước mẫu. Thống kê bán dùng đơn DA_XUAT/ngayXuat; thống kê nhập dùng ngayNhap. Dữ liệu báo cáo DTO không tạo bảng lưu riêng.

Nguồn: NH-PTTK.pdf; slide Tuần 08–12; format ShopMan đề 34 và GaraMan rút gọn đã thống nhất. 90 phút là lịch luyện, cần tập thao tác Visual Paradigm để đạt thời gian.
