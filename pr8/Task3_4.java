import java.util.Scanner;

public class Task3_4 {
    static final char[] UKR = {
        'а', 'б', 'в', 'г', 'ґ', 'д', 'е', 'є', 'ж', 'з',
        'и', 'і', 'ї', 'й', 'к', 'л', 'м', 'н', 'о', 'п',
        'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ',
        'ю', 'я'
    };

    static final String[] LAT = {
        "a", "b", "v", "h", "g", "d", "e", "ie", "zh", "z",
        "y", "i", "i", "i", "k", "l", "m", "n", "o", "p",
        "r", "s", "t", "u", "f", "kh", "ts", "ch", "sh", "shch",
        "iu", "ia"
    };

    static final char[] UKR_START = {'є', 'ї', 'й', 'ю', 'я'};
    static final String[] LAT_START = {"ye", "yi", "y", "yu", "ya"};

    public static void main(String[] args) {
        System.out.println("Практична робота №8");
        System.out.println("Виконав здобувач освіти: Савич Олексій");
        System.out.println("Варіант: 23");
        System.out.println("Завдання 3.4");

        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть текст: ");
        String input = sc.nextLine();

        String result = transliterate(input);
        System.out.println("Результат: " + result);
    }

    private static String transliterate(String text) {
        String res = "";
        boolean wordStart = true;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            char lower = Character.toLowerCase(c);
            boolean isUpper = Character.isUpperCase(c);

            // М'який знак та апостроф не передаються
            if (lower == 'ь' || c == '\'' || c == '’' || c == '`') {
                continue;
            }

            // Особливе сполучення "зг" -> "zgh"
            if (lower == 'з' && i + 1 < text.length() && Character.toLowerCase(text.charAt(i + 1)) == 'г') {
                res += isUpper ? "Zgh" : "zgh";
                i++; // пропускаємо наступну 'г'
                wordStart = false;
                continue;
            }

            String mapped = null;
            if (wordStart) {
                for (int k = 0; k < UKR_START.length; k++) {
                    if (UKR_START[k] == lower) {
                        mapped = LAT_START[k];
                        break;
                    }
                }
            }
            if (mapped == null) {
                for (int k = 0; k < UKR.length; k++) {
                    if (UKR[k] == lower) {
                        mapped = LAT[k];
                        break;
                    }
                }
            }

            if (mapped != null) {
                if (isUpper && mapped.length() > 0) {
                    mapped = Character.toUpperCase(mapped.charAt(0)) + mapped.substring(1);
                }
                res += mapped;
                wordStart = false;
            } else {
                res += c;
                wordStart = !Character.isLetter(c);
            }
        }
        return res;
    }
}
