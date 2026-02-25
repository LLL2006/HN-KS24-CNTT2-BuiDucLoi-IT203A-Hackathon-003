package Hackathon;

import java.util.Scanner;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chuỗi thứ nhất: ");
        String s1 = sc.nextLine();
        System.out.print("Chuỗi thứ 2: ");
        String s2 = sc.nextLine();

        // Loại bỏ khoảng trắng và đưa về viết thường
        s1 = s1.toLowerCase().replace(" ", "");
        s2 = s2.toLowerCase().replace(" ", "");

        if (s1.length() != s2.length()) {
            System.out.println("Hai chuỗi không phải là Anagram");
        } else {

        }
    }
}