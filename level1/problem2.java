package level1;

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter value: ");
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter index to modify: ");
        int index = scanner.nextInt();

        if (index < 0 || index >= arr.length) {
            System.err.println("Invalid index!");
            System.exit(0);
        }

        System.out.print("Enter new value: ");
        arr[index] = scanner.nextInt();
        System.out.println("Updated array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        scanner.close();
    }
}
