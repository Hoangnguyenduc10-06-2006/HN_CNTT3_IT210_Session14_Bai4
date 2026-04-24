Giải pháp 1: Transaction + trạng thái PENDING

Bắt đầu transaction
Tạo đơn hàng với trạng thái PENDING
Kiểm tra tồn kho → nếu đủ thì trừ kho
Thực hiện thanh toán
Nếu thành công → cập nhật trạng thái SUCCESS → commit
Nếu lỗi → rollback toàn bộ (đơn không lưu, kho không trừ)

Giải pháp 2: Interceptor hoặc Scheduled Task

Khi tạo đơn, có thể trừ kho trước hoặc giữ trạng thái tạm
Nếu lỗi xảy ra (ví dụ chưa thanh toán xong)
Dùng Interceptor hoặc Scheduled Task để quét các đơn PENDING quá thời gian


So sánh:

Tốc độ xử lý
Giải pháp 1: Nhanh (xử lý ngay trong transaction)
Giải pháp 2: Chậm hơn (phụ thuộc job chạy nền)
Độ an toàn dữ liệu
Giải pháp 1: Cao (rollback toàn bộ nếu lỗi)
Giải pháp 2: Trung bình (có thể delay hoàn kho)
Tài nguyên bộ nhớ
Giải pháp 1: Tốn ít
Giải pháp 2: Tốn thêm tài nguyên cho job nền
Độ phức tạp bảo trì
Giải pháp 1: Đơn giản
Giải pháp 2: Phức tạp hơn (phải quản lý scheduler/interceptor)

=>>>>> em chọn phương án 1