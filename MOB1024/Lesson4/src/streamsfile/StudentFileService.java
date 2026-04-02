/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streamsfile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author ADMIN
 */
public class StudentFileService {
    // Đọc ghi file đối tượng
    // Object Stream là cơ chế cho phép lưu trữ và khôi phục 
    //  đối tượng Java thông qua file 
    // Dự liệu dạng nhị phân (01)
    // Phương thức ghi đối tượng
    public void writeStudent(Student student, String fileName){
        try {
            // Tạo luồng ghi đối tượng ra file
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            // Ghi đối tượng vào file
            oos.writeObject(student);
            // Đóng luồng
            oos.close();
            // In ra thông báo
            System.out.println("Ghi doi tuong thanh cong");
        } catch (IOException e) {
            System.out.println("Loi ghi doi tuong: "+e.getMessage());
        }
        
    }
    // Đọc đối tượng từ file
    public Student readStudent(String fileName){
        try {
            // Tạo luồng đọc từ file
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            // Đọc và ép kiểu đối tượng
            Student st = (Student) ois.readObject();
            // Đóng luồng
            ois.close();
            // trả về đối tượng đã đọc
            return st;
        } catch (IOException e) {
            System.out.println("Loi doc doi tuong: "+e.getMessage());
        }catch(ClassNotFoundException e){
            System.out.println("Loi khong thay class: "+e.getMessage());
        }
        // trả về null nếu có lỗi
        return null;
    }
}
