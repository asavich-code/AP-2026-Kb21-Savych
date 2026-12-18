import java.util.Scanner;

public class Task1_6 {
    public static void main(String[] args) {
        System.out.println("Практична робота №8");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 1.6");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть рядок: ");
        String input = sc.nextLine();

        char[] chars = input.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (Character.isUpperCase(c)) {
                chars[i] = Character.toLowerCase(c);
            } else if (Character.isLowerCase(c)) {
                chars[i] = Character.toUpperCase(c);
            }
        }
        String result = new String(chars);

        System.out.println("Початковий рядок: " + input);
        System.out.println("Результат: " + result);
    }
}
