package level3;

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter cols: ");
        int cols = scanner.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.err.println("Invalid input!");
            System.exit(0);
        }

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                matrix[i][j] = scanner.nextInt();

        System.out.println("Transpose:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++)
                System.out.print(matrix[j][i] + " ");
            System.out.println();
        }

        scanner.close();
    }
}