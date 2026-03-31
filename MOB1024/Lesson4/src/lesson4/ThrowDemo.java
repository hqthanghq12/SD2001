/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lesson4;

/**
 *
 * @author ADMIN
 */
public class ThrowDemo {
    // Phương thưc tính tuổi
    public static void CheckAge(int age){
        // Nếu âm thì chủ động đưa ra ngoại lệ
        if(age < 0){
            throw new IllegalArgumentException("Tuoi phai lon hon 0");
        }
        // Nếu không thì tuổi hợp lệ
        System.out.println("Tuoi hop le");
    }
    public static void main(String[] args) {
        try {
            CheckAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: "+e.getMessage());
        }
    }
}
