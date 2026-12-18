import java.util.Scanner;

public class Praktikum1_5 {
    static Scanner sc = new Scanner(System.in);

    // 1) Функція введення та валідації строки (>= 2 слів, кожне >= 3 символів)
    static String readValidString() {
        while (true) {
            System.out.print("Введіть строку (мінімум 2 слова по 3+ символи): ");
            String line = sc.nextLine().trim();
            if (isValid(line)) {
                return line;
            }
            System.out.println("Помилка: строка має містити щонайменше 2 слова, кожне мінімум з 3 символів. Спробуйте ще раз.");
        }
    }

    private static boolean isValid(String line) {
        if (line.isEmpty()) return false;
        String[] parts = line.split(" ");
        int wordCount = 0;
        for (String p : parts) {
            if (!p.isEmpty()) {
                if (p.length() < 3) return false;
                wordCount++;
            }
        }
        return wordCount >= 2;
    }

    // 2) Перевертання всієї строки
    static String reverseString(String s) {
        char[] res = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            res[i] = s.charAt(s.length() - 1 - i);
        }
        return new String(res);
    }

    // 3) Перевертання кожного слова зі збереженням порядку слів
    static String reverseEachWord(String s) {
        String[] words = s.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            if (i > 0) result += " ";
            result += reverseString(words[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Практикум 1.5 - Робота з користувальницькими функціями в Java");
        String text = readValidString();

        System.out.println("Оберіть дію:");
        System.out.println("2 - перевернути всю строку");
        System.out.println("3 - перевернути кожне слово (порядок слів не змінюється)");
        System.out.print("Ваш вибір: ");
        int choice = sc.nextInt();

        if (choice == 2) {
            System.out.println("Результат: " + reverseString(text));
        } else if (choice == 3) {
            System.out.println("Результат: " + reverseEachWord(text));
        } else {
            System.out.println("Невірний вибір.");
        }
    }
}
