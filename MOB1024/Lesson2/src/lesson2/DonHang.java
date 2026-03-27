/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lesson2;

/**
 *
 * @author ADMIN
 */
public class DonHang {
    private int id;
    private  String hoTenKH;
    private TrangThai trangThai; // Enum dùng là kiểu dữ liệu của thuộc tính
    // Phương thức khởi tạo
    DonHang(int id, String hoTenKH, TrangThai trangThai){
        this.id = id;
        this.hoTenKH = hoTenKH;
        this.trangThai = trangThai;
    }
    public TrangThai getTrangThai(){
        return this.trangThai;
    }
    public void setTrangThai(TrangThai trangThai){
        this.trangThai = trangThai;
    }
    // Bài tập viết 1 phương thứ kiểm tra trang thái đơn hàng và hiển thị ra thời gian cần chờ
    
}
