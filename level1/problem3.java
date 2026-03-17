package level1;

import java.util.Scanner;

public class problem3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.err.println("Invalid size!");
            System.exit(0);
        }

        int[] arr = new int[size];
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter value: ");
            arr[i] = scanner.nextInt();
            sum += arr[i];
        }

        System.out.println("Sum = " + sum);

        scanner.close();
    }
}