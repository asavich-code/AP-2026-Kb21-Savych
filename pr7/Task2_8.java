import java.util.Random;
import java.util.Scanner;

public class Task2_8 {
    public static void main(String[] args) {
        System.out.println("Практична робота №7");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.8");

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
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = rnd.nextInt(19) - 9; // -9..9
            }
        }

        System.out.println("Початкова матриця:");
        for (int[] row : a) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3d", row[j]);
                if (j < n - 1) System.out.print(" ");
            }
            System.out.println();
        }

        int[] rowMin = new int[m];
        for (int i = 0; i < m; i++) {
            int mn = a[i][0];
            for (int j = 1; j < n; j++) if (a[i][j] < mn) mn = a[i][j];
            rowMin[i] = mn;
        }

        int[] colMax = new int[n];
        for (int j = 0; j < n; j++) {
            int mx = a[0][j];
            for (int i = 1; i < m; i++) if (a[i][j] > mx) mx = a[i][j];
            colMax[j] = mx;
        }

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == rowMin[i] && a[i][j] == colMax[j]) {
                    System.out.println("Сідлова точка: " + a[i][j] + " (" + i + ", " + j + ")");
                    count++;
                }
            }
        }
        if (count == 0) {
            System.out.println("Сідлових точок немає");
        }
    }
}
