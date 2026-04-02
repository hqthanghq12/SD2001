/*
Stored Procedure là gì?
Stored Procedure là tập hợp các câu lệnh SQL
được lưu trữ trong CSDL để tái sử dụng, hỗ trợ xử lý
nhanh và chính xác
*/
-- Lấy toàn bộ thông tin của nhân viên có ID = 1
SELECT * 
FROM NHANVIEN
WHERE ID = 1
GO -- Tách các khối lệnh
-- Nếu mỗi tôi cần lấy thông tin của 1 nv có id khác
-- nhau thì sao ????? 
/* 
Cú pháp:
CREATE PROCEDURE tên thủ tục
@tham số 1 <kiểu dữ liệu>
@tham số 2 <kiểu dữ liệu>
....
@tham số n <kiểu dữ liệu>
AS 
BEGIN
<Các lệnh xử lý>
END;
Lưu ý:
CREATE PROCEDURE có thể ghi tắt là CREATE PROC
Tên hàm, tên biến không được phân biệt giữa viết hoa 
và viết thường
- có tham số bắt buộc và tham số mặc định
- thực thi
 Dùng EXEC hoặc EXECUTE 
*/
-- Ví lấy thông tin nhân viên theo id
CREATE PROC getIDNhanVien
@IDNV int -- Tham số đầu vào 
AS
BEGIN
SELECT * 
FROM NHANVIEN
WHERE ID = @IDNV;
END
GO 
-- Gọi thủ tục
EXEC getIDNhanVien 4
GO
-- Lấy thông tin của nhân viên theo mã nhân viên (BT)
-- Tham số đầu ra
CREATE PROC countIDPNhanVien
@idP int,  -- Tham số đầu vào
@soLuong  int OUTPUT -- Tham số đầu ra
AS
BEGIN
SELECT @soLuong = COUNT(*) 
FROM NHANVIEN
WHERE IDPHG = @idP;
END;
GO
-- Khai báo biến
DECLARE @tongSoLuong int;
EXEC countIDPNhanVien 2, @tongSoLuong OUTPUT;
PRINT N'Số lượng nhân viên của phòng có id = 2 là:'
+cast(@tongSoLuong AS VARCHAR(2))
GO
/* Dùng OUTPUT phù hợp với khi cần trả về 1 giá trị
SELECT thì phù hợp khi trả ra nhiều dòng
*/
-- Xóa PROCEDURE
DROP PROC countIDPNhanVien
GO
-- KẾT HỢP Đa lênh
-- Nhập vào mã nhân viên và cho biết lương nhân viên 
-- thuộc mức nào
-- Lương >= 14000000 -> lương cao
-- Lương >= 12000000 -> lương khá
-- Còn lại là lương TB
CREATE PROC xepLoaiLuongNhanVien
@maNV VARCHAR(10)
AS
BEGIN
-- khai báo biến
DECLARE @luong DECIMAL(18,2);
-- Lấy lương nhân viên
SELECT @luong = LUONG
FROM NHANVIEN
WHERE MANV = @maNV
-- Kiểm tra xem có lương không
	IF @luong IS NULL
	BEGIN
	PRINT N'Không thấy mã nhân viên';
	END
	ELSE IF @luong >= 14000000
	BEGIN
	PRINT N'Lương Cao';
	END
	ELSE IF @luong >= 12000000
	BEGIN
	PRINT N'Lương Khá';
	END
	ELSE
	BEGIN
	PRINT N'Lương TB';
	END
END;
GO
EXEC xepLoaiLuongNhanVien 'NV002'