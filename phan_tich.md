# Phân tích về việc thay thế in console bằng exception

Khi chương trình chạy, nếu role không phải là Admin thì đoạn code chỉ thực hiện thao tác in thông báo ra màn hình console. Vì đây chỉ là hành động hiển thị thông tin nên luồng thực thi vẫn được tiếp tục bình thường, các lệnh phía sau vẫn được chạy như khi role hợp lệ.

Trong khi đó, nếu thay phần in console bằng việc ném ra một exception, hành vi của chương trình sẽ khác hẳn. Khi exception được throw, luồng xử lý hiện tại sẽ bị dừng lại ngay lập tức tại vị trí đó, các bước còn lại của method không được thực thi nữa, trừ khi có cơ chế bắt và xử lý exception ở tầng phía trên.
