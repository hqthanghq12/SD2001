/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lesson4;

/**
 *
 * @author ADMIN
 */
public class Lesson4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Exception là lỗi xảy ra lúc chạy chương trình mà không phải là lỗi cú pháp.
        // ví dụ
//        int a = 5;
//        int b = 0;
//        System.out.println("a/b = "+a/b);
         // truy cấp phần tử mảng vượt chỉ số
         // đọc file không tồn tại 
         // ...
         // Phân loại
         // Chia thành 2 loại chính
         // Checked Exception:
         // Kiểm tra tại thời điểm biên dịch code
         // Bắt buộc phải xử lý băng try-catch hoặc throws
         // Thường liên quan đến file, database, network
         // Ví dụ: IOException, SQLException, ...
         // Unchecked Exception:
         // Lỗi xảy ra khi runtime
         // Thường không bắt buộc xử lý (Nhưng nên xử lý)
         // Thương do lỗi logic
         // Ví dụ: ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException
         // Xử lý ngoại với try-catch-finally
         // Cú pháp:
         /*
            try {
                <code có thể gây ra lỗi>
            }catch(ExceptionType e){
                <Code xử lý lỗi>
            }finally{
                <Code luôn luôn chạy (Thường dùng để tài nguyên)>
            }
         */
         // Ví dụ
         try {
             // Khai báo 2 số nguyên
             int a = 5;
             int b = 0;
             // Thực hiên chia cho 0 -> Gây ra lỗi
             int result = a/b;
             // in kết quả (Không được chạy vì trước câu lệnh này đã phát sinh lỗi)
             System.out.println("Ket qua: "+result);
         }catch(ArithmeticException e){
             System.out.println("Loi: Khong the chia cho 0");
             System.out.println("Chi tiet loi: "+ e.getMessage());
         }finally{
             System.out.println("Ket thuc chuong trinh");
         }
         // Bắt nhiều loại lỗi
         try {
            // Khai báo 1 mảng số nguyên
            int[] numbers = {10, 20, 0}; // index chạy từ 0 -> 2 (có 3 pt)
    // index chạy từ 0 -> n - 1 với n là số pt trong mảng 
            // Try cập phân tử -> gây ra lỗi
             System.out.println("Phan tu tai index so 5");
            // Chia cho 0 -> gây ra lỗi
            int result = numbers[0] / numbers[2];
             System.out.println("Ket qua chia: "+ result);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            // Xử lý lỗi truy cập sai vị trí
             System.out.println("Loi: Vuot chi so mang");
        }catch(ArithmeticException e){
            // Xử lý lỗi chia cho 0
             System.out.println("Loi khong the chia het cho 0");
        }catch(Exception e){
            // Bắt các lỗi khác
             System.out.println("Loi khac: "+e.getMessage());
        }finally{
             System.out.println("Da xu ly xong");
         }
         // Throw và Throws
         // throw: Dùng đề chủ động phát sinh ngoại lệ
         // throws: dùng để khai báo phương thức có thể phát sinh ngoại lệ
         // và đẩy ra nơi gọi
         // Phân biệt nhanh
         // throw: ném 1 lỗi cụ thể
         // throws: khai báo có thể ném lỗi
    }
    
}
