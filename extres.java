import java.util.Scanner;

public class extres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int k = scanner.nextInt();
        k = k % n;

        if (k != 0) {
            int[] temp = new int[n];


            System.arraycopy(array, n - k, temp, 0, k);

            System.arraycopy(array, 0, temp, k, n - k);

            array = temp;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }

        scanner.close();
    }
}