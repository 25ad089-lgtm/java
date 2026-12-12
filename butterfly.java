import java.util.Scanner;

class butterfly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        // Upper half
        for (int i = 1; i <= rows; i++) {
            for (int star = 1; star <= i; star++) {
                System.out.print("*");
            }

            for (int space = 1; space <= 2 * (rows - i); space++) {
                System.out.print(" ");
            }

            for (int star = 1; star <= i; star++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half
        for (int i = rows - 1; i >= 1; i--) {
            for (int star = 1; star <= i; star++) {
                System.out.print("*");
            }

            for (int space = 1; space <= 2 * (rows - i); space++) {
                System.out.print(" ");
            }

            for (int star = 1; star <= i; star++) {
                System.out.print("*");
            }

            System.out.println();
        }

        int number = 100;
        String text = String.valueOf(number);
        String text2 = Integer.toString(number);

        sc.close();
    }
}
