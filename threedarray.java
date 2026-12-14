import java.util.Scanner;

public class threedarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of layers: ");
        int layers = scanner.nextInt();
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();

        int[][][] numbers = new int[layers][rows][columns];

        for (int layer = 0; layer < layers; layer++) {
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    System.out.print("Enter value for [" + layer + "][" + row + "][" + column + "]: ");
                    numbers[layer][row][column] = scanner.nextInt();
                }
            }
        }

        System.out.println("3D array:");
        for (int layer = 0; layer < layers; layer++) {
            System.out.println("Layer " + layer + ":");
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    System.out.print(numbers[layer][row][column] + " ");
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}