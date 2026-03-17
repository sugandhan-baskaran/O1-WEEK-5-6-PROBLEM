package level2;

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = scanner.nextInt();
        if (size <= 0) {
            System.err.println("Invalid size!");
            System.exit(0);
        }
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter value: ");
            arr[i] = scanner.nextInt();
        }
        System.out.println("Reversed array:");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }
        scanner.close();
    }
}