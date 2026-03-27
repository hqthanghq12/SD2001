/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lesson3;

import java.util.*;
import java.util.function.*;
/**
 *
 * @author ADMIN
 */
public class Lesson3 {
    // Lambda
    // Trước java 8, java thiên về OOP
    // Lambda cho phép truyền hành vi thành tham số.
    // Lợi ích
    // code ngắn hơn
    // dễ đọc hơn nếu dùng đúng
    // hỗ trợ song song tốt hơna
    public static void main(String[] args) {
        // TODO code application logic here
        // Sort 
        List<String> names = Arrays.asList("Lan", "An", "Binh");
//        Collections.sort(names, new Comparator<String>() {
//            @Override
//            public int compare(String s1, String s2) {
//               return s1.compareTo(s2);
//            }   
//        });
//        System.out.println(names);
        // Sort bằng lambda
        Collections.sort(names, (s1,s2)->s1.compareTo(s2));
        System.out.println(names);
        // Cú pháp 
        // (tham số) -> {Tham hàm} 
        // Giải thích
        // Bên phải -> : Danh sách tham số
        // Bên trái ->: Phần xử lý
        // Trong các trường hợp rút gọn thì
        // 1 tham số thì có bỏ ()
        // 1 lệnh ở phần xử lý có thể bỏ {} và return
        // có ngoặc
        MathOperation add = (a, b)-> {return a + b;};
        // interface phổ biến
        // Predicate<T>: Kiểm tra điều kiện, trả về boolean
        Predicate<Integer> isEven = n -> n%2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));
        // Lambda tiếp theo
        // Consumer<T> – nhận dữ liệu, xử lý, không trả về
        Consumer<String> printer = s -> System.out.println("Hello " + s);
        printer.accept("Java");
        // Function<T, R> – nhận kiểu T, trả về kiểu R
        Function<String, Integer> lengthFunc = s -> s.length();
        System.out.println(lengthFunc.apply("Lambda")); // 6
        // Supplier<T> – không nhận tham số, trả về dữ liệu
        Supplier<Double> randomizer = () -> Math.random();
        System.out.println(randomizer.get());
        // Method Reference: Nếu lambda chỉ gọi lại một method có sẵn, ta có thể viết gọn bằng ::.
        names.forEach(System.out::println);
        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);
        // Effectively Final: 
        // Dùng được biến ngoài lambda
        // Nhưng biến đó không được thay đổi sau khi gán
        // Gọi là final hoặc effectively final
        int factor = 2;
        Function<Integer, Integer> doubler = n -> n * factor;
        System.out.println(doubler.apply(5)); // 10
        // factor = 3; // lỗi nếu thay đổi sau khi lambda dùng nó
    }
    interface MathOperation {
        int operate(int a, int b);
    }
}
