import java.util.Scanner;

public class Task2_4 {
    static int gcdCalls = 0;
    static int powerCalls = 0;

    static int gcdRec(int a, int b) {
        gcdCalls++;
        a = Math.abs(a);
        b = Math.abs(b);
        if (b == 0) return a;
        return gcdRec(b, a % b);
    }

    static long fastPower(long x, int n) {
        powerCalls++;
        if (n < 0) {
            throw new IllegalArgumentException("Степінь n має бути невід'ємним");
        }
        if (n == 0) return 1;
        if (n % 2 == 0) {
            long half = fastPower(x, n / 2);
            return half * half;
        }
        return x * fastPower(x, n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Практична робота №9");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.4");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть a: ");
        int a = sc.nextInt();
        System.out.print("Введіть b: ");
        int b = sc.nextInt();
        System.out.print("Введіть x: ");
        long x = sc.nextLong();
        System.out.print("Введіть n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Помилка: n не може бути від'ємним");
            return;
        }

        gcdCalls = 0;
        powerCalls = 0;

        int g = gcdRec(a, b);
        long p = fastPower(x, n);

        System.out.println("НСД(" + a + ", " + b + ") = " + g + " (викликів: " + gcdCalls + ")");
        System.out.println(x + "^" + n + " = " + p + " (викликів: " + powerCalls + ")");
        System.out.println("Кількість множень у звичайному циклі: " + n);
    }
}
