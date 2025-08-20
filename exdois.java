import java.util.Scanner;

public class exdois {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        boolean palindromo = true;
        for (int i = 0; i < n / 2; i++) {
            if (array[i] != array[n - 1 - i]) {
                palindromo = false;
                break;
            }
        }

        System.out.println(palindromo ? "é palíndromo" : "não é palíndromo");
        scanner.close();
    }
}
