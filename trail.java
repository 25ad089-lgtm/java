public class Main {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40, 50};

        // Insert element at index 2
        a[2] = 99;

        // Display array
        for (int i = 0; i < a.length; i++) {
            System.out.println("Index " + i + " = " + a[i]);
        }
    }
}