import java.util.Scanner;

public class Task3_9 {
    public static void main(String[] args) {
        System.out.println("Практична робота №6");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 3.9");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть розмір масиву N: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Помилка: розмір масиву має бути додатним.");
            return;
        }

        int[] arr = new int[n];
        System.out.print("Введіть елементи масиву через пробіл: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Початковий масив: " + arrayToString(arr));

        if (n < 2) {
            System.out.println("Масив не містить двох різних значень.");
            return;
        }

        Integer max1 = null;
        Integer max2 = null;
        for (int v : arr) {
            if (max1 == null || v > max1) {
                if (max1 != null && v != max1) {
                    max2 = max1;
                }
                max1 = v;
            } else if (v != max1 && (max2 == null || v > max2)) {
                max2 = v;
            }
        }

        if (max2 == null) {
            System.out.println("Масив не містить двох різних значень.");
        } else {
            System.out.println("Друге найбільше різне значення: " + max2);
        }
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
