-So sánh HQL và Native Query

HQL và Native SQL đều dùng để truy vấn dữ liệu, nhưng khác nhau ở cách tiếp cận.

Native SQL làm việc trực tiếp với bảng và cột trong database, nên khi thay đổi cấu trúc như đổi tên cột hoặc bảng thì phải sửa lại toàn bộ câu query trong code.

Trong khi đó, HQL làm việc với Entity và thuộc tính của đối tượng Java

-Tại sao HQL lại giúp mã nguồn an toàn hơn khi cấu hình Database thay đổi

Khi bạn sử dụng Native SQL, câu lệnh truy vấn là một chuỗi văn bản (String) mà trình biên dịch Java không thể kiểm tra tính đúng đắn. Khi bạn đổi tên cột expiryDate thành exp_date trong DB, ứng dụng vẫn khởi chạy nhưng sẽ báo lỗi khi thực thi.

Với HQL, câu truy vấn gắn liền với lớp Entity. Hibernate đóng vai trò là lớp đệm. Nếu cấu trúc Database thay đổi, bạn chỉ cần điều chỉnh annotation @Column trong file Entity. Toàn bộ các câu query HQL đang chạy sẽ tự động nhận diện thay đổi đó mà không cần sửa lại một dòng code logic nào.