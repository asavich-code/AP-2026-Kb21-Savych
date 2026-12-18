import java.util.Scanner;

public class Task2_3 {
    public static void main(String[] args) {
        System.out.println("Практична робота №6");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.3");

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

        // Реверс без додаткового масиву
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        System.out.println("Результат: " + arrayToString(arr));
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
