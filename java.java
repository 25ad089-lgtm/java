
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = {10, 20, 30, 40, 50};

        System.out.println("Enter index:");
        int index = sc.nextInt();

        System.out.println("Enter element:");
        int n = sc.nextInt();

        a[index] = n;

        System.out.println("Updated array:");

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
