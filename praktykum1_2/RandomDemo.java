import java.util.Random;
import java.util.Scanner;

public class RandomDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть кількість чисел N: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Помилка: N має бути додатним.");
            return;
        }

        System.out.println("Випадкові цілі числа від -50 до 50 (Random):");
        for (int i = 0; i < n; i++) {
            int val = random.nextInt(101) - 50;
            System.out.print(val + (i < n - 1 ? " " : "\n"));
        }

        System.out.println("Випадкові дробові числа від 0.0 до 10.0 (Math.random):");
        for (int i = 0; i < n; i++) {
            double val = Math.random() * 10.0;
            System.out.printf("%.2f%s", val, (i < n - 1 ? " " : "\n"));
        }
    }
}
