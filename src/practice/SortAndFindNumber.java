package practice;

import java.util.Scanner;

public class SortAndFindNumber {
    public static void checkInt(Scanner sc) {
        if (!sc.hasNextInt()) {
            System.err.println("Số nhập vào phải là số nguyên!");
            sc.close();
        }
    }

    public static void linearSearch(int[] arr, int x) {
        int position = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                position = i;
                break;
            }
            position = -1;
        }
        if (position != -1) {
            System.out.printf("Số %d có tại vị trí %d\n", x, position);
        } else {
            System.out.printf("Không tìm thấy số %d trong mảng\n", x);
        }
    }

    public static void binarySearch(int[] arr, int x) {
        int left = 0;
        int right = arr.length - 1;
        int position = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == x) {
                position = mid;
                break;
            }
            if (arr[mid] < x) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
            position = -1;
        }
        if (position != -1) {
            System.out.printf("Số %d có tại vị trí %d\n", x, position);
        } else {
            System.out.printf("Không tìm thấy số %d trong mảng\n", x);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        checkInt(scanner);
        int size = Integer.parseInt(scanner.nextLine());

        if (size <= 0) {
            System.err.println("Mảng không có phần tử");
            scanner.close(); // Dừng chương trình
            return;
        }

        int[] arr = new int[size];
        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < size; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            checkInt(scanner);
            arr[i] = Integer.parseInt(scanner.nextLine());
        }

        for (int i = 0; i < size - 1; i++) {
            int maxIdx = i;

            for (int j = i + 1; j < size; j++) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }

        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.print("\nNhập số cần tìm: ");
        checkInt(scanner);
//          Tìm kiếm tuyến tính
        int number = Integer.parseInt(scanner.nextLine());
        linearSearch(arr, number);
//          Tìm kiếm nhị phân
        binarySearch(arr, number);
        scanner.close();
    }
}
