import java.util.Scanner;

public class Task3_4 {
    public static void main(String[] args) {
        System.out.println("Практична робота №7");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 3.4");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть N: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Помилка: N має бути додатним");
            return;
        }

        int[][][] cube = new int[n][n][n];
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                for (int z = 0; z < n; z++) {
                    cube[x][y][z] = 100 * x + 10 * y + z;
                }
            }
        }

        System.out.print("Введіть вісь (x, y або z): ");
        String axis = sc.next().toLowerCase();
        if (!axis.equals("x") && !axis.equals("y") && !axis.equals("z")) {
            System.out.println("Помилка: некоректна вісь");
            return;
        }

        System.out.print("Введіть індекс: ");
        int idx = sc.nextInt();
        if (idx < 0 || idx >= n) {
            System.out.println("Помилка: індекс поза межами [0, " + (n - 1) + "]");
            return;
        }

        int sliceSum = 0;
        System.out.println("Переріз:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val;
                if (axis.equals("x")) val = cube[idx][i][j];
                else if (axis.equals("y")) val = cube[i][idx][j];
                else val = cube[i][j][idx];
                sliceSum += val;
                System.out.printf("%4d", val);
                if (j < n - 1) System.out.print(" ");
            }
            System.out.println();
        }

        int diagSum = 0;
        for (int i = 0; i < n; i++) {
            diagSum += cube[i][i][i];
        }

        System.out.println("Сума перерізу: " + sliceSum);
        System.out.println("Сума просторової діагоналі: " + diagSum);
    }
}
