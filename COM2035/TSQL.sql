--T-SQL
-- T-SQL là gì?
-- T-SQL là một ngôn ngữ lập trình database
-- hướng thủ tục độc quyền của nhà MS sử dụng 
-- trong SQL
-- Tổ chức theo các khối lệnh
-- Bắt đầu bằng BEGIN và kết thúc bởi END, 
-- ngăn cách giữa các lệnh bằng ;
-- Biến
-- Biến là gì?
-- Phân loại
-- Biến vô hướng: Lưu trữ giá trị đơn (Giá trị
-- dữ liệu tiêu chuẩn) như là int, varchar, date, ...
-- Biến bảng: Lưu trữ dữ liệu tập hợp như 1 bảng tạm thời
-- Khai báo biến
-- Cú pháp: DECLARE @<tên biến> <kiểu dữ liệu>
BEGIN
DECLARE @chieuDai int, @chieuRong int;
DECLARE @dienTich int;
-- khai báo biến chiều rộng và diện tích KDL int
-- Gán giá trị cho biến
--C1: SET - không thể gán nhiều biến
-- Cú pháp: SET @<tên biến> = <biểu thức>
SET @chieuDai = 5;
SET @chieuRong = 10;
SET @dienTich = @chieuRong*@chieuDai;
-- C2: SELECT - có thể gán nhiều biến
-- Cú pháp: SELECT @<tên biến> = <biểu thức>
SELECT  @chieuDai = 5, @chieuRong = 10;
-- In biến
-- C1: PRINT @<tên biến>
PRINT N'Chiều Dài: '+ convert(varchar(10), @chieuDai);
-- C2: SELECT @<tên biến>
SELECT @chieuRong AS N'Chiều Rộng', @dienTich;
-- Kết hợp với bảng
-- C1: SET - Chỉ nhận 1 giá trị
SELECT ID FROM NHANVIEN;
DECLARE @danhSach int;
SET @danhSach = (SELECT Count(*) FROM NHANVIEN);
SELECT @danhSach;
-- C2: SELECT - Nhận 1 giá trị nhưng có nhiều giá trị
-- sẽ lấy giá trị cuối
SELECT @danhSach =  Count(*) FROM NHANVIEN -- Nhận 1 gt
SELECT @danhSach;
SELECT @danhSach =  ID FROM NHANVIEN -- Nhận danh sách
SELECT @danhSach;
-- Biến bảng
-- Khai báo
/*
	DECLARE @<tên biến> TABLE (
	<tên cột 1> <kiểu dữ liệu> <Các thuộc tính>,
	<tên cột 2> <kiểu dữ liệu> <Các thuộc tính>,
	....
	<tên cột n> <kiểu dữ liệu> <Các thuộc tính>,
	)
*/
DECLARE @nhanVien TABLE (
	ID INT IDENTITY(1,1) PRIMARY KEY,
    MANV VARCHAR(10) NOT NULL UNIQUE,
    HONV NVARCHAR(30) NOT NULL,
	TENNV NVARCHAR(30) NOT NULL
);
-- Thêm dữ liệu vào bảng
-- C1
--INSERT INTO @nhanVien (MANV, HONV, TENNV) 
--VALUES ('NV001', N'Nguyễn', N'A');
-- C2
INSERT INTO @nhanVien (MANV, HONV, TENNV) 
	SELECT MANV, HONV, TENNV FROM NHANVIEN;
-- Truy vấn 
SELECT * FROM @nhanVien;
-- Bài tập: Hãy viết thêm chỉnh sửa và xóa trong biến nhanVien
END;