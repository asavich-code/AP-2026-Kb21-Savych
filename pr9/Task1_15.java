import java.util.Scanner;

public class Task1_15 {
    static double compound(double principal, double ratePercent, int years) {
        if (principal <= 0 || ratePercent <= 0 || years < 0) {
            throw new IllegalArgumentException("Сума і ставка мають бути додатними, кількість років - невід'ємною");
        }
        double amount = principal;
        double factor = 1.0 + ratePercent / 100.0;
        for (int i = 0; i < years; i++) {
            amount *= factor;
        }
        return amount;
    }

    public static void main(String[] args) {
        System.out.println("Практична робота №9");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 1.15");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть суму депозиту: ");
        double principal = sc.nextDouble();
        System.out.print("Введіть річну ставку (%): ");
        double rate = sc.nextDouble();
        System.out.print("Введіть кількість років: ");
        int years = sc.nextInt();

        if (principal <= 0 || rate <= 0 || years < 0) {
            System.out.println("Помилка: некоректні вхідні дані");
            return;
        }

        System.out.println("Рік | Сума на кінець року");
        for (int y = 1; y <= years; y++) {
            System.out.printf("%3d | %.2f%n", y, compound(principal, rate, y));
        }
    }
}
