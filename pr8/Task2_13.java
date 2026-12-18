import java.util.Scanner;

public class Task2_13 {
    public static void main(String[] args) {
        System.out.println("Практична робота №8");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 2.13");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть текст: ");
        String input = sc.nextLine();

        String[] rawWords = input.trim().split(" ");
        String foundList = "";
        int count = 0;
        String longest = "";

        for (String raw : rawWords) {
            String word = stripPunct(raw);
            if (word.length() >= 2 && isPalindrome(word)) {
                if (count > 0) foundList += ", ";
                foundList += word;
                count++;
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }

        if (count == 0) {
            System.out.println("Слів-паліндромів не знайдено.");
        } else {
            System.out.println("Знайдені паліндроми: " + foundList);
            System.out.println("Кількість: " + count);
            System.out.println("Найдовший паліндром: " + longest);
        }
    }

    private static String stripPunct(String s) {
        int start = 0;
        int end = s.length() - 1;
        while (start <= end && isStripChar(s.charAt(start))) start++;
        while (end >= start && isStripChar(s.charAt(end))) end--;
        return start <= end ? s.substring(start, end + 1) : "";
    }

    private static boolean isStripChar(char c) {
        return c == '.' || c == ',' || c == '!' || c == '?' || c == ';' || c == ':';
    }

    private static boolean isPalindrome(String s) {
        String lower = s.toLowerCase();
        int l = 0, r = lower.length() - 1;
        while (l < r) {
            if (lower.charAt(l) != lower.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}
