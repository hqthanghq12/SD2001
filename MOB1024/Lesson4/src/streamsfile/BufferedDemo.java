/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streamsfile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author ADMIN
 */
public class BufferedDemo {
    // BufferedReader và BufferedWriter 
    // Đây là lớp bọc cho FileReader và FileWriter 
    // Dùng Buffered để tăng hiệu xuất
    // BufferedReader tiện vì hỗ trợ đọc tầng dòng
    public static void main(String[] args) {
        // Ghi và đọc file
        try {
            // Ghi file
            BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"));
            // Ghi dữ liệu tầng dòng
            bw.write("SV01 - Nguyen Van A");
            bw.newLine(); // Xuống dòng
            bw.write("SV02 - Nguyen Van B");
            bw.newLine();
            // Đóng luồng
            bw.close();
            // Hiển thị thông báo nếu thành công
            System.out.println("Ghi file thanh cong");
            // Đọc dữ liệu
            BufferedReader br = new BufferedReader(new FileReader("output.txt"));
            String line;
            // Đọc tầng dòng
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
            // Đóng luồng
            br.close();
            
        } catch (IOException e) {
            System.out.println("Loi thao tac: "+e.getMessage());
        }
    }
}
