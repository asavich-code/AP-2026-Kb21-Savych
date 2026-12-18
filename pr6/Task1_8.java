import java.util.Scanner;

public class Task1_8 {
    public static void main(String[] args) {
        System.out.println("Практична робота №6");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 1.8");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть розмір масиву N: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Помилка: розмір масиву має бути додатним.");
            return;
        }

        double[] arr = new double[n];
        System.out.print("Введіть елементи масиву через пробіл: ");
        double sum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
            sum += arr[i];
        }

        double avg = sum / n;
        int countAbove = 0;
        for (double v : arr) {
            if (v > avg) {
                countAbove++;
            }
        }

        System.out.println("Масив: " + arrayToString(arr));
        System.out.printf("Середнє арифметичне: %.5f%n", avg);
        System.out.println("Кількість елементів, більших за середнє: " + countAbove);
    }

    private static String arrayToString(double[] arr) {
        String s = "[";
        for (int i = 0; i < arr.length; i++) {
            s += (arr[i] == (long) arr[i] ? String.valueOf((long) arr[i]) : String.valueOf(arr[i]));
            if (i < arr.length - 1) s += ", ";
        }
        return s + "]";
    }
}
