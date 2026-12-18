import java.util.Random;
import java.util.Scanner;

public class Task1_13 {
    public static void main(String[] args) {
        System.out.println("Практична робота №6");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 1.13");

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву N: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Помилка: розмір масиву має бути додатним.");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(101) - 50; // від -50 до 50
        }
        System.out.println("Початковий масив: " + arrayToString(arr));

        System.out.print("Введіть ненульове ціле число K: ");
        int k = sc.nextInt();
        if (k == 0) {
            System.out.println("Помилка: K не може дорівнювати нулю.");
            return;
        }

        int count = 0;
        String res = "[";
        for (int v : arr) {
            if (v % k == 0) {
                if (count > 0) res += ", ";
                res += v;
                count++;
            }
        }
        res += "]";

        System.out.println("Елементи, кратні " + k + ": " + res);
        System.out.println("Кількість: " + count);
    }

    private static String arrayToString(int[] arr) {
        String s = "[";
        for (int i = 0; i < arr.length; i++) {
            s += arr[i];
            if (i < arr.length - 1) s += ", ";
        }
        return s + "]";
    }
}
