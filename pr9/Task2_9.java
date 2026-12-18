import java.util.Scanner;

public class Task2_9 {
    static long recCalls = 0;

    static long binomialRec(int n, int k) {
        recCalls++;
        if (k < 0 || k > n || n > 60) {
            throw new IllegalArgumentException("Некоректні параметри n=" + n + ", k=" + k);
        }
        if (k == 0 || k == n) return 1;
        return binomialRec(n - 1, k - 1) + binomialRec(n - 1, k);
    }

    static long binomial(int n, int k) {
        if (k < 0 || k > n || n > 60) {
            throw new IllegalArgumentException("Некоректні параметри n=" + n + ", k=" + k);
        }
        if (k > n - k) k = n - k;
        long res = 1;
        for (int i = 1; i <= k; i++) {
            res = res * (n - k + i) / i;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println("Практична робота №9");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.9");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть N: ");
        int n = sc.nextInt();
        if (n < 0 || n > 60) {
            System.out.println("Помилка: N має бути від 0 до 60");
            return;
        }

        System.out.println("Трикутник Паскаля:");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(binomial(i, j) + (j < i ? " " : ""));
            }
            System.out.println();
        }

        int k = n / 2;
        recCalls = 0;
        long iterVal = binomial(n, k);
        long recVal = binomialRec(n, k);

        System.out.println("C(" + n + ", " + k + ") ітеративно = " + iterVal);
        System.out.println("C(" + n + ", " + k + ") рекурсивно = " + recVal + " (викликів: " + recCalls + ")");
    }
}
