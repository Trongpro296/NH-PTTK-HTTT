GARAMAN – ĐỀ 29 – MẪU LUYỆN 90 PHÚT

  UC1: Đặt lịch hẹn trực tuyến
  UC2: Thống kê dịch vụ/phụ tùng theo doanh thu

MỞ TỆP
- GaraMan-De29.pdf: bài mẫu 8 trang. Trang 1–7: đủ 5 câu; trang 8: cách lấy dữ kiện từng câu và phân bổ 90 phút.
- GaraMan-De29.docx: bản Word chỉnh sửa được; đã ghép đủ hình.
- GaraMan-De29.vpp: dự án Visual Paradigm CE 18.0, có 8 biểu đồ sửa được.
- GaraMan-De29.xml: mô hình XML nhập/xuất với Visual Paradigm.
- BieuDo/: 8 ảnh PNG xuất trực tiếp từ Visual Paradigm, cũng là ảnh dùng trong Word/PDF.
- DeBai.pdf: trang đề gốc trong NH-PTTK.pdf, đề 29 (trang PDF 30).
- Java/src/: khung Java có package view, dao, model; đã biên dịch bằng JDK 17 với --release 8.
- GaraMan-De29.sql: bảng, khóa, ràng buộc và view SQL minh họa (nếu có).
- TruyVanMau.sql: truy vấn mẫu riêng cho hai UC.

CÁCH ĐỌC
Giữ cùng tên và kiểu từ Câu 2 → 3 → 4 → 5. Câu 3 dùng ba ô chính view–DAO–model cho mỗi UC: view chỉ có thành phần giao diện, DAO tổng hợp thao tác, model có dữ liệu và get/set. Các thực thể phụ thể hiện qua kiểu tham số/kết quả và Câu 2. Đây là mẫu ôn tập rút gọn đã thống nhất; khi yêu cầu thiết kế đầy đủ, tách DAO và màn hình theo slide.

JAVA VÀ SQL
Java là khung lớp cho Câu 4b, có getter/setter và mô tả trách nhiệm DAO. DAO abstract; chưa triển khai JDBC, sự kiện màn hình, in hoặc thanh toán. Kiểu UI trong PDF ánh xạ sang Swing trong tệp .java; triển khai web cần thay bằng thành phần JSP/HTML tương ứng.
Biên dịch tại thư mục này bằng PowerShell:
  $javaFiles = @(Get-ChildItem -LiteralPath Java/src -Recurse -Filter *.java | ForEach-Object FullName)
  javac --release 8 -encoding UTF-8 -d Java/build @javaFiles
SQL dùng MySQL 8.0.16+; tạo schema trống, chạy GaraMan-De29.sql trước, rồi TruyVanMau.sql. Truy vấn dùng tham số dữ liệu mẫu cần thay theo dữ liệu của bạn.

ĐIỂM CẦN GIỮ
Chỉ tính hóa đơn đã thu, lọc ngày thanh toán và dùng donGiaChot. Khi bấm xem chi tiết phải giữ cùng hạng mục và kỳ thống kê.
Doanh thu hạng mục lấy số lượng × giá chốt trên dòng hóa đơn đã thanh toán; lọc ngày thu, không dùng giá hiện hành hoặc lịch hẹn. Khung giờ là cấu hình đầu vào của gara.

Nguồn học: NH-PTTK.pdf; slide Tuần 08–12 và mẫu GaraMan rút gọn đã thống nhất. 90 phút là lịch luyện đề, cần tập thao tác Visual Paradigm để đạt thời gian này.
