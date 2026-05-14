Phần 1 - Phân tích logic: Hãy chỉ ra 2 điểm sai sót trong cách đặt tên hàm Derived Query 
trên so với quy tắc nghiệp vụ. Đưa ra một ví dụ dữ liệu (Test case) cụ thể để chứng minh
code cũ sẽ trả về sai kết quả

- 2 điểm thiếu sót:
    + bỏ qua sản phẩm giá = 10M
    + Thiếu kiểm tra còn hàng trong kho
- ví dụ code trả về sai:
    + TestCase :Người dùng lọc danh mục Điện thoại với mức giá tối đa 10.000.000.

Kết quả mong muốn: Chỉ trả về sản phẩm ID 1 và ID 2 (vì ID 2 có giá bằng mứcmax và còn hàng; ID 3 bị loại vì hết hàng).
Kết quả thực tế từ code cũ (PriceLessThan):
Sản phẩm ID 2 (Giá 10.000.000) sẽ không được trả về (vì 10.000.000 không nhỏ hơn 10.000.000).