/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lesson2;

/**
 *
 * @author ADMIN
 */
public class Lesson2 {

    // Enum là gì?
    // - Enum là một kiểu dữ liệu đặc biệt trong java dùng để biểu diễn một tập hợp 
    // các giá trị cố định, có ý nghĩa
    // Các giá trị trong enum đc xác định ngay tại thời điểm biên dịch và không thể thay
    // đổi trong quá trình chạy chương trình
    // Ví dụ: 1 KH vào website đặt trà sữa. Sau khi KH đã lựa trọn xong trà sữa, kích thước
    // topping ... thì KH sẽ tiến hành đặt hàng. Sau khi kh bấm đặt hàng thì đơn hàng
    // sẽ cần phải trải qua những trạng thái sau:
    // 1- Nhận đơn
    // 2- Tìm tài xế
    // 3- Thực hiện
    // 4- Giao hàng
    public static void main(String[] args) {
        // TODO code application logic here
        TrangThai tt = TrangThai.NHAN_DON;
        System.out.println("Hien thi"+tt.thoiGian);
        // Lấy toàn bộ danh sách: value()
        for(TrangThai trangThai : TrangThai.values()){
            System.out.println("Trang thai don hang: "+trangThai);
        }
        // Khởi tạo đơn hàng
        DonHang dh = new DonHang(1, "Nguyen Van A", TrangThai.NHAN_DON);
    }
    
}
