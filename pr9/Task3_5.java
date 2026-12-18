import java.util.Scanner;

public class Task3_5 {
    static int checkGrade(int grade) {
        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Некоректна оцінка: " + grade);
        }
        return grade;
    }

    static double average(int[] grades) {
        if (grades.length == 0) {
            throw new IllegalArgumentException("Немає оцінок");
        }
        int sum = 0;
        for (int g : grades) {
            sum += checkGrade(g);
        }
        return (double) sum / grades.length;
    }

    static String report(int[] grades) {
        double avg = average(grades);
        return String.format("Середній бал: %.2f", avg);
    }

    /*
     * Пояснення різниці:
     * - У методі завдання (main) перехоплення винятку відбувається на верхньому рівні стеку викликів,
     *   тому перша ж некоректна оцінка перериває виконання checkGrade -> average -> report,
     *   і результат не обчислюється.
     * - У методі averageSkipInvalid перехоплення відбувається всередині циклу для кожної оцінки окремо,
     *   тому некоректні оцінки просто пропускаються, а цикл продовжує обробку решти коректних значень.
     */
    static double averageSkipInvalid(int[] grades) {
        int sum = 0;
        int valid = 0;
        for (int g : grades) {
            try {
                sum += checkGrade(g);
                valid++;
            } catch (IllegalArgumentException e) {
                // пропускаємо некоректну оцінку
            }
        }
        if (valid == 0) {
            throw new IllegalArgumentException("Немає коректних оцінок");
        }
        return (double) sum / valid;
    }

    public static void main(String[] args) {
        System.out.println("Практична робота №9");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 3.5");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть N: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Помилка: N не може бути від'ємним");
            return;
        }

        int[] grades = new int[n];
        if (n > 0) {
            System.out.print("Введіть оцінки через пробіл: ");
            for (int i = 0; i < n; i++) grades[i] = sc.nextInt();
        }

        try {
            System.out.println(report(grades));
        } catch (IllegalArgumentException e) {
            StackTraceElement top = e.getStackTrace()[0];
            System.out.println("Виняток: " + e.getMessage());
            System.out.println("Метод: " + top.getMethodName() + ", рядок: " + top.getLineNumber());
        } finally {
            System.out.println("Обробку завершено");
        }

        int skipped = 0;
        for (int g : grades) {
            if (g < 1 || g > 12) skipped++;
        }
        try {
            double avgValid = averageSkipInvalid(grades);
            System.out.printf("Середній бал за коректними оцінками: %.2f%n", avgValid);
            System.out.println("Пропущено некоректних оцінок: " + skipped);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
