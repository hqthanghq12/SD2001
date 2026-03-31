/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lesson4;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 *
 * @author ADMIN
 */
public class ThrowsDemo {
    // Khai bao phương thức có thể phát sinh ra lỗi
    public static void readFile() throws FileNotFoundException{
        // Nếu file không tồn tại -> đưa lỗi vào FileNotFoundException
        FileInputStream fis = new FileInputStream("data.txt");
        // Nếu có file in thông báo
        System.out.println("Co file");
    }
    public static void main(String[] args) {
        try {
            readFile();
        } catch (FileNotFoundException e) {
            System.out.println("Loi khong tim thay file");
        }
    }
}
