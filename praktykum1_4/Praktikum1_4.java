import java.util.Random;
import java.util.Scanner;

public class Praktikum1_4 {
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    public static void main(String[] args) {
        System.out.println("Практикум 1.4 - Завдання на двовимірні масиви");
        System.out.println("Оберіть номер завдання (1-14): ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 -> task1();
            case 2 -> task2();
            case 3 -> task3();
            case 4 -> task4();
            case 5 -> task5();
            case 6 -> task6();
            case 7 -> task7();
            case 8 -> task8();
            case 9 -> task9();
            case 10 -> task10();
            case 11 -> task11();
            case 12 -> task12();
            case 13 -> task13();
            case 14 -> task14();
            default -> System.out.println("Невірний номер завдання.");
        }
    }

    static int[][] randomIntMatrix(int m, int n, int min, int max) {
        int[][] a = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = rnd.nextInt(max - min + 1) + min;
        return a;
    }

    static void printMatrix(int[][] a) {
        for (int[] row : a) {
            for (int v : row) System.out.printf("%5d", v);
            System.out.println();
        }
    }

    static void printMatrix(double[][] a) {
        for (double[] row : a) {
            for (double v : row) System.out.printf("%7.2f", v);
            System.out.println();
        }
    }

    // 1. Відбір >0 або <0 в одновимірний масив
    static void task1() {
        int[][] a = randomIntMatrix(3, 4, -10, 10);
        System.out.println("Матриця:");
        printMatrix(a);
        System.out.print("Введіть умову (1 - більше 0, 2 - менше 0): ");
        int cond = sc.nextInt();
        int count = 0;
        for (int[] row : a) for (int v : row) if ((cond == 1 && v > 0) || (cond == 2 && v < 0)) count++;
        int[] res = new int[count];
        int idx = 0;
        for (int[] row : a) for (int v : row) if ((cond == 1 && v > 0) || (cond == 2 && v < 0)) res[idx++] = v;
        System.out.print("Результат: [");
        for (int i = 0; i < res.length; i++) System.out.print(res[i] + (i < res.length - 1 ? ", " : ""));
        System.out.println("]");
    }

    // 2. Середнє значення кожного стовпця
    static void task2() {
        int[][] a = randomIntMatrix(3, 4, 1, 20);
        System.out.println("Матриця:");
        printMatrix(a);
        for (int j = 0; j < a[0].length; j++) {
            double s = 0;
            for (int i = 0; i < a.length; i++) s += a[i][j];
            System.out.printf("Стовпець %d: %.2f%n", j, s / a.length);
        }
    }

    // 3. Симетричність щодо головної та додаткової діагоналі
    static void task3() {
        System.out.print("Введіть N: ");
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        System.out.println("Введіть елементи матриці:");
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) a[i][j] = sc.nextInt();
        boolean mainSym = true, secSym = true;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                if (a[i][j] != a[j][i]) mainSym = false;
                if (a[i][j] != a[n - 1 - j][n - 1 - i]) secSym = false;
            }
        System.out.println("Головна діагональ: " + (mainSym ? "симетрична" : "не симетрична"));
        System.out.println("Додаткова діагональ: " + (secSym ? "симетрична" : "не симетрична"));
    }

    // 4. Транспонована матриця
    static void task4() {
        int n = 4;
        int[][] a = randomIntMatrix(n, n, 0, 9);
        int[][] t = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) t[j][i] = a[i][j];
        System.out.println("Початкова:");
        printMatrix(a);
        System.out.println("Транспонована:");
        printMatrix(t);
    }

    // 5. Шахова дошка
    static void task5() {
        System.out.println("   A  B  C  D  E  F  G  H");
        for (int i = 8; i >= 1; i--) {
            System.out.print(i + " ");
            for (int j = 0; j < 8; j++) {
                System.out.print(((i + j) % 2 == 0 ? " # " : " . "));
            }
            System.out.println();
        }
    }

    // 6. Визначник матриці 5x5
    static void task6() {
        int[][] a = randomIntMatrix(5, 5, -5, 5);
        System.out.println("Матриця 5x5:");
        printMatrix(a);
        double[][] d = new double[5][5];
        for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) d[i][j] = a[i][j];
        System.out.printf("Визначник: %.2f%n", determinant(d));
    }

    static double determinant(double[][] m) {
        int n = m.length;
        if (n == 1) return m[0][0];
        if (n == 2) return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        double det = 0;
        for (int col = 0; col < n; col++) {
            det += (col % 2 == 0 ? 1 : -1) * m[0][col] * determinant(minor(m, 0, col));
        }
        return det;
    }

    static double[][] minor(double[][] m, int r, int c) {
        int n = m.length;
        double[][] res = new double[n - 1][n - 1];
        int ri = 0;
        for (int i = 0; i < n; i++) {
            if (i == r) continue;
            int ci = 0;
            for (int j = 0; j < n; j++) {
                if (j == c) continue;
                res[ri][ci++] = m[i][j];
            }
            ri++;
        }
        return res;
    }

    // 7. Мінор матриці
    static void task7() {
        System.out.print("Введіть розмір N: ");
        int n = sc.nextInt();
        int[][] a = randomIntMatrix(n, n, -9, 9);
        printMatrix(a);
        System.out.print("Введіть рядок і стовпець (0.." + (n - 1) + "): ");
        int r = sc.nextInt(), c = sc.nextInt();
        double[][] d = new double[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) d[i][j] = a[i][j];
        System.out.printf("Мінор M[%d][%d] = %.2f%n", r, c, determinant(minor(d, r, c)));
    }

    // 8. Зубчастий пірамідальний масив
    static void task8() {
        int rows = 5, num = 1;
        int[][] p = new int[rows][];
        for (int i = 0; i < rows; i++) {
            p[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) p[i][j] = num++;
        }
        System.out.println("Звичайний порядок:");
        for (int i = 0; i < rows; i++) {
            for (int s = 0; s < rows - i; s++) System.out.print("  ");
            for (int v : p[i]) System.out.printf("%3d ", v);
            System.out.println();
        }
        System.out.println("Зворотний порядок:");
        for (int i = rows - 1; i >= 0; i--) {
            for (int s = 0; s < rows - i; s++) System.out.print("  ");
            for (int v : p[i]) System.out.printf("%3d ", v);
            System.out.println();
        }
    }

    // 9. Квадратний корінь для елементів з непарним індексом рядка або стовпця
    static void task9() {
        double[][] a = new double[3][4];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++)
                a[i][j] = rnd.nextDouble() * 100;
        System.out.println("До:");
        printMatrix(a);
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++)
                if (i % 2 != 0 || j % 2 != 0) a[i][j] = Math.sqrt(a[i][j]);
        System.out.println("Після:");
        printMatrix(a);
    }

    // 10. Сума 2 елементів і середнє 3 елементів
    static void task10() {
        double[][] a = new double[3][3];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) a[i][j] = Math.round(rnd.nextDouble() * 1000) / 10.0;
        printMatrix(a);
        System.out.print("Введіть координати 1-го елемента (r c): ");
        int r1 = sc.nextInt(), c1 = sc.nextInt();
        System.out.print("Введіть координати 2-го елемента (r c): ");
        int r2 = sc.nextInt(), c2 = sc.nextInt();
        System.out.print("Введіть координати 3-го елемента (r c): ");
        int r3 = sc.nextInt(), c3 = sc.nextInt();
        System.out.printf("Сума перших двох: %.2f%n", a[r1][c1] + a[r2][c2]);
        System.out.printf("Середнє трьох: %.2f%n", (a[r1][c1] + a[r2][c2] + a[r3][c3]) / 3.0);
    }

    // 11. Двовимірний масив рядків
    static void task11() {
        String[] words = {"Java", "Код", "Масив", "Рядок", "Дані", "Тест"};
        String[][] a = new String[3][3];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) a[i][j] = words[rnd.nextInt(words.length)];
        System.out.print("Введіть номер рядка (0-2): ");
        int r = sc.nextInt();
        for (String s : a[r]) System.out.print(s + " ");
        System.out.println();
    }

    // 12. Сума діагоналей і середнє геометричне кутів
    static void task12() {
        int n = 4;
        int[][] a = randomIntMatrix(n, n, 1, 10);
        printMatrix(a);
        int d1 = 0, d2 = 0;
        for (int i = 0; i < n; i++) {
            d1 += a[i][i];
            d2 += a[i][n - 1 - i];
        }
        double geom = Math.pow(a[0][0] * a[0][n - 1] * a[n - 1][0] * a[n - 1][n - 1], 0.25);
        System.out.println("Головна діагональ: " + d1 + ", додаткова: " + d2);
        System.out.printf("Середнє геометричне кутів: %.2f%n", geom);
    }

    // 13. Обмін двох елементів
    static void task13() {
        System.out.print("Введіть M та N: ");
        int m = sc.nextInt(), n = sc.nextInt();
        int[][] a = randomIntMatrix(m, n, 0, 50);
        printMatrix(a);
        System.out.print("Введіть позиції r1 c1 r2 c2: ");
        int r1 = sc.nextInt(), c1 = sc.nextInt(), r2 = sc.nextInt(), c2 = sc.nextInt();
        int tmp = a[r1][c1];
        a[r1][c1] = a[r2][c2];
        a[r2][c2] = tmp;
        System.out.println("Після обміну:");
        printMatrix(a);
    }

    // 14. Календар на місяць (1 січня = понеділок)
    static void task14() {
        System.out.print("Введіть номер місяця (1-12): ");
        int month = sc.nextInt();
        System.out.print("Рік високосний? (true/false): ");
        boolean leap = sc.nextBoolean();
        int[] days = {31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int start = 0;
        for (int i = 0; i < month - 1; i++) start = (start + days[i]) % 7;
        System.out.println("Пн Вт Ср Чт Пт Сб Нд");
        for (int i = 0; i < start; i++) System.out.print("   ");
        for (int d = 1; d <= days[month - 1]; d++) {
            System.out.printf("%2d ", d);
            if ((start + d) % 7 == 0) System.out.println();
        }
        System.out.println();
    }
}
