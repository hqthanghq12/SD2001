/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streamsfile;

import java.io.*;

/**
 *
 * @author ADMIN
 */
public class Main {
    /*
    Input Streams dùng để đọc dữ liệu từ nguồn vào chương trình
    Output Streams dùng để ghi dữ liệu từ chương trình ra đích
    ví dụ:
    - Đọc file danh sách sinh viên
    - Ghi hóa đơn ra file
    - ...
    Vai trò của I/O
    I/O giúp lưu trữ dữ liệu lâu dài, đọc lại khi cần
    và là nền tảng cho file, database, network
    Nếu không có file: Sau khi tắt chương trình là dữ liệu sẽ mất
    Nếu có file: Lần sau mở vẫn còn
    Phân biệt byte stream và character stream
    Byte Stream: Input Stream, Output Stream
    Character Stream: Reader, Writer
    Byte Stream: Thích hợp cho file nhị phân(01), ảnh, audio, object
    Character Stream: Phù hợp với các file dạng văn bản, chuỗi ký tự
    */
    // Đọc ghi file
    public static void main(String[] args) {
        // Ghi file bằng FileWriter
        try {
            // Tạo đối tượng FileWriter để ghi dữ liệu vào file
            FileWriter writer = new FileWriter("output.txt");
            // Nếu có file sằn thì không tạo mới
            // Còn chưa có sẽ tự động tạo
            // Ghi chuỗi vào file
            writer.write("Xin chao ca nha\n");
            writer.write("Xin chao ca lop");
            // Đóng luồng
            writer.close();
            // Thông báo
            System.out.println("Ghi file thanh cong");
        } catch (IOException e) {
            System.out.println("Loi: "+e.getMessage());
        }
        // Đọc file bằng FileReader
        try {
            // Tạo đối tượng FileReader để đọc dữ liệu từ file output.txt
            FileReader reader = new FileReader("output.txt");
            // Khai báo biến để lưu từng ký tự đọc được
            int ch;
            // Đọc lần lượt tầng ký tự cho đến đến khi gặp -1(kt file)
            while ((ch  = reader.read()) != -1 ) {
               // Ép kiểu từ int và char hiển thi ký tự
                System.out.println((char) ch);
            }
            // Đóng luồng
            reader.close();
            
        } catch (IOException e) {
            System.out.println("Loi doc file: "+e.getMessage());
        }
        // Ghi đối tượng
        // Tạo service xử lý file
        StudentFileService service = new StudentFileService();
        // Tạo đối tượng
        Student st = new Student(1, "Nguyen Van C", 8.5);
        // Ghi đối tượng vào file
        service.writeStudent(st, "student.csv");
        // Đọc dữ liệu
        Student result = service.readStudent("student.csv");
        // Hiển dữ liệu đã đọc
        if(result != null){
            System.out.println(result);
        }
    }
    
}
