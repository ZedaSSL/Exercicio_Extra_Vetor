import java.util.Scanner;

public class exum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (n == 1) {
            System.out.println("é serrilhado");
            scanner.close();
            return;
        }

        boolean esperadoMaior = array[0] > array[1];
        if (array[0] == array[1]) {
            System.out.println("não é serrilhado");
            scanner.close();
            return;
        }

        for (int i = 1; i < n - 1; i++) {
            if (esperadoMaior) {
                if (array[i] <= array[i + 1]) {
                    System.out.println("não é serrilhado");
                    scanner.close();
                    return;
                }
            } else {
                if (array[i] >= array[i + 1]) {
                    System.out.println("não é serrilhado");
                    scanner.close();
                    return;
                }
            }
            esperadoMaior = !esperadoMaior;
        }

        System.out.println("é serrilhado");
        scanner.close();
    }
}
