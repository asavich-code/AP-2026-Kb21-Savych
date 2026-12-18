import java.util.Scanner;

public class Task2_8 {
    public static void main(String[] args) {
        System.out.println("Практична робота №8");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.8");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть текст: ");
        String input = sc.nextLine();

        String trimmed = input.trim();
        if (trimmed.length() == 0) {
            System.out.println("Початковий текст: " + input);
            System.out.println("Відформатований текст: ");
            System.out.println("Кількість речень: 0");
            return;
        }

        // 1. Зведення груп пробілів до одного
        String collapsed = "";
        boolean prevSpace = false;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c == ' ' || c == '\t') {
                if (!prevSpace) {
                    collapsed += ' ';
                    prevSpace = true;
                }
            } else {
                collapsed += c;
                prevSpace = false;
            }
        }

        // 2. Видалення пробілів перед . , ! ? та додавання одного пробілу після них
        String spaced = "";
        for (int i = 0; i < collapsed.length(); i++) {
            char c = collapsed.charAt(i);
            if (isPunct(c)) {
                // прибрати пробіл перед розділовим знаком
                if (spaced.length() > 0 && spaced.charAt(spaced.length() - 1) == ' ') {
                    spaced = spaced.substring(0, spaced.length() - 1);
                }
                spaced += c;
                // додати рівно один пробіл після (якщо не останній символ і наступний не пробіл/знак)
                if (i < collapsed.length() - 1) {
                    char next = collapsed.charAt(i + 1);
                    if (next != ' ') {
                        spaced += ' ';
                    }
                }
            } else {
                spaced += c;
            }
        }

        // Прибрати можливий пробіл в кінці
        spaced = spaced.trim();

        // 3. Велика літера на початку тексту і після . ! ? + підрахунок речень
        char[] chars = spaced.toCharArray();
        boolean capNext = true;
        int sentences = 0;
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (capNext && Character.isLetter(c)) {
                chars[i] = Character.toUpperCase(c);
                capNext = false;
            }
            if (c == '.' || c == '!' || c == '?') {
                sentences++;
                capNext = true;
            }
        }

        String formatted = new String(chars);
        System.out.println("Початковий текст: " + input);
        System.out.println("Відформатований текст: " + formatted);
        System.out.println("Кількість речень: " + sentences);
    }

    private static boolean isPunct(char c) {
        return c == '.' || c == ',' || c == '!' || c == '?';
    }
}
