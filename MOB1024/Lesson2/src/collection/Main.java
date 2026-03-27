/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author ADMIN
 */
public class Main {
        public static void main(String[] args) {
            // Mảng là gì?
            // Mảng là một tập hợp các pt có cùng 1 kdl, đc lưu trữ liên tiếp trong bộ nhớ
            // Mỗi phần tử được truy cập thông qua một chỉ số (index), bắt đầu từ 0
            // Mảng có kích thước cố định
            // Khai báo mảng: Kiểu dữ liệu[] tên mảng;
            // Khai báo 1 mảng số nguyên
            int[] soNguyen;
            soNguyen = new int[5];
            // Truy cập
            // Thêm giá trị vào mảng thông qua chỉ số
            soNguyen[0] = 6;
            // hiển thị gtri
            System.out.println("Gia tri la: "+soNguyen[0]);
            // Collection là gì?
            // Collection là tập hợp các đối tượng dduicc lưu trữ 
            // và quản lý trong Java
            // Collection cho phép lưu trữ nhiều pt và cùng kdl
            // Linh hoạt hơn mảng
            // Có nhánh chính sau:
            // List: có thứ tự, có trùng lặp
            // Set: không trùng lặp
            // Queue: vào trước thì ra trước
            // List: là 1 loại collection dùng để lưu trữ các pt theo 
            // thứ tự
            // Các phần tử trong list
            // - Có thể trung lặp
            // - Đc sắp xếp theo thứ tự thêm vào
            // - Có thể truy cập thông qua index
            List<String>  names = new ArrayList<>();
            // Thêm
            names.add("Nam"); // 0
            names.add("Son"); // 1
            // Thêm tên 5 người vào list
            System.out.println("Phan tu co index 1: "+names.get(1));
            // Cập nhập
            names.set(1, "Trung");
            System.out.println("Phan tu co index 1 sau chinh sua: "+names.get(1));
            // Xóa
            names.remove("Trung");
            System.out.println("Sau xoa: "+names);
            // Duyệt bằng for
            for(String name : names){
                System.out.println(name);
            }
            // Set: là 1 loại trong Collection dung để lưu trữ các pt
            // không trùng lặp
            // Các pt trong set
            // - Không có phép pt trung lặp trong set (xử lý tự động, k cần lt thêm)
            // - không có index
            // - phù hợp khi cần du liệu là duy nhất
            Set<String> svcode = new HashSet<>();
            // Thêm
            svcode.add("PH123");
            svcode.add("PH234");
            svcode.add("PH123");// Trùng
            System.out.println(svcode);
            // hiện thị
            System.out.println("Sinh vien co ma PH123 k: "+svcode.contains("PH123"));
            // Xóa
            svcode.remove("PH234");
            System.out.println("Sau xoa"+svcode);
            //  Map giống như 1 cuốn từ điển: 
            // Tra cứu theo từ  khóa
            // Map có cấu trúc dữ liệu dùng để lưu trữ 
            // theo cặp key -> value
            // Ví dụ: 
            // SV01 -> Nguyễn Văn A
            // SV02 -> Nguyễn Văn B
            // - Các phần tử trong Map
            // Mỗi key là duy nhất
            // value có thể trùng
            // Truy xuất bằng key (Không truy bằng index)
            // HashMap là loại dùng duy nhất
            // HashMap cơ bản
            Map<String, String> sinhVien = new HashMap<>();
            // Thêm
            sinhVien.put("SV01", "Nguyen Van A");
            sinhVien.put("SV02", "Nguyen Van B");
            // Hiện thị
            System.out.println("Ten sinh vien SV02: "
                    +sinhVien.get("SV02"));
            // Cập nhật
            sinhVien.put("SV02", "Tran Thi B");
            System.out.println("Ten sinh vien SV02: "
                    +sinhVien.get("SV02"));
            // Xóa 
            sinhVien.remove("SV02");
            System.out.println("sinh vien con lai: "
                    +sinhVien);
        }
}
