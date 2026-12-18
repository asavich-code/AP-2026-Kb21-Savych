import java.util.Random;
import java.util.Scanner;

public class Task1_23 {
    public static void main(String[] args) {
        System.out.println("Практична робота №7");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 1.23");

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Введіть M: ");
        int m = sc.nextInt();
        System.out.print("Введіть N: ");
        int n = sc.nextInt();
        if (m <= 0 || n <= 0) {
            System.out.println("Помилка: розміри матриці мають бути додатними");
            return;
        }

        int[][] a = new int[m][n];
        int[][] b = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = rnd.nextInt(3); // 0..2
                b[i][j] = rnd.nextInt(3); // 0..2
            }
        }

        System.out.println("Початкова матриця:");
        printMatrix(a);
        System.out.println("Друга матриця:");
        printMatrix(b);

        int matches = 0;
        String positions = "";
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == b[i][j]) {
                    if (matches > 0) positions += ", ";
                    positions += "(" + i + ", " + j + ")";
                    matches++;
                }
            }
        }

        System.out.println("Кількість збігів: " + matches);
        System.out.println("Позиції: " + positions);
        System.out.println("Однакові: " + (matches == m * n ? "так" : "ні"));
    }

    private static void printMatrix(int[][] mat) {
        for (int[] row : mat) {
            for (int i = 0; i < row.length; i++) {
                System.out.printf("%3d", row[i]);
                if (i < row.length - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }
}
