import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        int rows = 3;
        int columns = 3;
        int[][] firstMatrix = new int[rows][columns];
        int[][] secondMatrix = new int[rows][columns];
        int[][] sum = new int[rows][columns];

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the elements of the first 3x3 matrix:");
            readMatrix(sc, firstMatrix, rows, columns);

            System.out.println("Enter the elements of the second 3x3 matrix:");
            readMatrix(sc, secondMatrix, rows, columns);

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    sum[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
                }
            }

            System.out.println("Sum of the matrices:");
            printMatrix(sum, rows, columns);
        }
    }

    private static void readMatrix(Scanner sc, int[][] matrix, int rows, int columns) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
    }

    private static void printMatrix(int[][] matrix, int rows, int columns) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
