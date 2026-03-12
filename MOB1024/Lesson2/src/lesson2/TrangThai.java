/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package lesson2;

/**
 *
 * @author ADMIN
 */
// Phạm vi truy cập
//public - Ở đâu cũng có thể truy cập
// protected - Kế thưa + Cùng gói
// private - Chỉ mình tôi
// default - nội bộ gói
public enum TrangThai {
    // Viết hoa tất cả
    NHAN_DON(5),
    TIM_TAI_XE(5),
    THUC_HIEN(15),
    GIAO_HANG(10);
    int thoiGian;
    // Phương thức khởi tạo
    TrangThai(int thoiGian){
        this.thoiGian = thoiGian;
    }
}
