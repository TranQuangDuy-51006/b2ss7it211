# Phân tích

Trong mã nguồn hiện tại, Aspect `SecurityAspect` sử dụng @Before Advice để kiểm tra quyền.
Tuy nhiên, @Before Advice chỉ chạy **trước khi phương thức gốc thực thi**,
nó không có khả năng ngăn chặn luồng xử lý.

Việc chỉ in ra log bằng `System.out.println` không hề chặn luồng, nên sau khi in cảnh báo,
phương thức gốc vẫn tiếp tục chạy bình thường.
Đây là lý do tại sao logic thêm sản phẩm vẫn thực thi dù người dùng không có quyền.

Muốn chặn hành động, ta phải **ném ngoại lệ** (RuntimeException hoặc AccessDeniedException).
Khi ngoại lệ được ném ra, luồng thực thi sẽ bị ngắt ngay lập tức và phương thức gốc sẽ không được gọi.
