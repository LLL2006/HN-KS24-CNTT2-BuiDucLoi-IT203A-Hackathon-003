package Hackathon;

import java.util.Scanner;

public class Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Phần 1: Loại bỏ phần tử trùng
        System.out.print("Nhập số phần tử của mảng n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        int[] result = new int[n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            boolean isExist = false;
            // Kiểm tra xem số này đã có trong mảng chưa
            for (int j = 0; j < k; j++) {
                if (arr[i] == result[j]) {
                    isExist = true;
                    break;
                }
            }
            // Nếu chưa có thì mới đưa vào mảng kết quả
            if (!isExist) {
                result[k++] = arr[i];
            }
        }

        System.out.print("Mảng sau khi loại bỏ trùng: ");
        for (int i = 0; i < k; i++) {
            System.out.print(result[i] + " ");
        }

        // Phần 2: Tìm đoạn tăng liên tiếp dài nhất
        System.out.print("\nNhập số phần tử mảng m: ");
        int m = sc.nextInt();
        int[] arr1 = new int[m];
        for (int i = 0; i < m; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr1[i] = sc.nextInt();
        }

        int maxLen = 1, currentLen = 1;
        int maxStart = 0, currentStart = 0;

        for (int i = 1; i < m; i++) {
            if (arr1[i] > arr1[i - 1]) {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                    maxStart = currentStart;
                }
            } else {
                currentLen = 1;
                currentStart = i;
            }
        }
        System.out.println("Độ dài: " + maxLen);
        System.out.print("Đoạn tăng dài nhất: ");
        for (int i = maxStart; i < maxStart + maxLen; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println("\nTừ vị trí: " + maxStart + " đến " + (maxStart + maxLen - 1));
    }
}