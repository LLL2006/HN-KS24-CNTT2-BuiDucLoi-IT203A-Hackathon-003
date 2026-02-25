package Hackathon;

import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Phần 1: Chuẩn hóa chuỗi
        System.out.print("Nhập chuỗi cần chuẩn hóa: ");
        String input = sc.nextLine();

        String inputTrimmed = input.trim().toLowerCase();
        String[] words = inputTrimmed.split(" ");
        String cleanInput = "";

        for (String word : words) {
            if (!word.isEmpty()) {
                // Viết hoa chữ cái đầu + phần còn lại của từ
                String firstChar = word.substring(0, 1).toUpperCase();
                String remainingChars = word.substring(1);
                cleanInput += firstChar + remainingChars + " ";
            }
        }
        cleanInput = cleanInput.trim();
        System.out.println("Chuỗi sau khi chuẩn hóa: " + cleanInput);

        // Phần 2: Kiểm tra email
        System.out.println("\nNhập email: ");
        String email = sc.nextLine();

        int atCount = 0;
        int atIndex = -1;

        // Duyệt một vòng để đếm @ và tìm vị trí của nó
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                atCount++;
                atIndex = i;
            }
        }

        // - Phải có đúng 1 kí tự @
        // - Không chứa khoảng trắng
        // - Dấu chấm phải nằm sau @ ít nhất 1 vị trí và không ở cuối chuỗi
        if (atCount == 1 && !email.contains(" ") && email.indexOf('.', atIndex + 1) < email.length() - 1 && email.indexOf('.', atIndex + 1) != -1) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }
    }
}