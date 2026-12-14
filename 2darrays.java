import java.util.Scanner;

class TwoDArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();

        int[][] numbers = new int[rows][columns];

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print("Enter value for [" + row + "][" + column + "]: ");
                numbers[row][column] = scanner.nextInt();
            }
        }

        System.out.println("2D array:");
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print(numbers[row][column] + " ");
                
            }
            System.out.println();
        }

        scanner.close();
    }
}
