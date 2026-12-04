import java.util.Scanner;

public class Main {

    enum Language { KYRGYZ, ENGLISH, RUSSIAN }

    // Function 1: adds a word to the StringBuilder (with a space if there is already text)
    private static void appendWord(StringBuilder sb, String word) {
        if (sb.length() > 0) sb.append(" ");
        sb.append(word);
    }

    // ============================= KYRGYZ =============================
    private static final String[] KY_ONES = {
            "", "бир", "эки", "үч", "төрт", "беш", "алты", "жети", "сегиз", "тогуз"
    };

    private static final String[] KY_TENS = {
            "", "он", "жыйырма", "отуз", "кырк", "элүү", "алтымыш", "жетимиш", "сексен", "токсон"
    };

    // Function 2: Kyrgyz words for 1..999
    private static String kyUpTo999(int num) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int tens = (num % 100) / 10;
        int ones = num % 10;

        if (hundreds > 0) {
            appendWord(result, hundreds == 1 ? "жүз" : KY_ONES[hundreds] + " жүз");
        }
        if (tens > 0) appendWord(result, KY_TENS[tens]);
        if (ones > 0) appendWord(result, KY_ONES[ones]);
        return result.toString();
    }

    // Function 3: Kyrgyz words for 0..1000000
    private static String kyConvert(int number) {
        if (number == 0) return "нөл";
        if (number == 1_000_000) return "бир миллион";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) {
            appendWord(result, thousands == 1 ? "миң" : kyUpTo999(thousands) + " миң");
        }
        if (remainder > 0) appendWord(result, kyUpTo999(remainder));
        return result.toString();
    }

    // ============================= ENGLISH =============================
    private static final String[] EN_ONES = {
            "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
            "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen",
            "seventeen", "eighteen", "nineteen"
    };

    private static final String[] EN_TENS = {
            "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    };

    // Function 4: English words for 1..999
    private static String enUpTo999(int num) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int remainder = num % 100;

        if (hundreds > 0) {
            appendWord(result, EN_ONES[hundreds] + " hundred");
        }
        if (remainder > 0) {
            if (remainder < 20) {
                appendWord(result, EN_ONES[remainder]);
            } else {
                String word = EN_TENS[remainder / 10];
                if (remainder % 10 > 0) word += "-" + EN_ONES[remainder % 10];
                appendWord(result, word);
            }
        }
        return result.toString();
    }

    // Function 5: English words for 0..1000000
    private static String enConvert(int number) {
        if (number == 0) return "zero";
        if (number == 1_000_000) return "one million";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) appendWord(result, enUpTo999(thousands) + " thousand");
        if (remainder > 0) appendWord(result, enUpTo999(remainder));
        return result.toString();
    }

    // ============================= RUSSIAN =============================
    private static final String[] RU_ONES_M = {
            "", "один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"
    };

    // Feminine forms (used for thousands: одна, две)
    private static final String[] RU_ONES_F = {
            "", "одна", "две", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"
    };

    private static final String[] RU_TEENS = {
            "десять", "одиннадцать", "двенадцать", "тринадцать", "четырнадцать",
            "пятнадцать", "шестнадцать", "семнадцать", "восемнадцать", "девятнадцать"
    };

    private static final String[] RU_TENS = {
            "", "", "двадцать", "тридцать", "сорок", "пятьдесят",
            "шестьдесят", "семьдесят", "восемьдесят", "девяносто"
    };

    private static final String[] RU_HUNDREDS = {
            "", "сто", "двести", "триста", "четыреста", "пятьсот",
            "шестьсот", "семьсот", "восемьсот", "девятьсот"
    };

    // Function 6: Russian words for 1..999 (feminine = true for thousands)
    private static String ruUpTo999(int num, boolean feminine) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int remainder = num % 100;
        int tens = remainder / 10;
        int ones = remainder % 10;

        if (hundreds > 0) appendWord(result, RU_HUNDREDS[hundreds]);

        if (remainder >= 10 && remainder <= 19) {
            appendWord(result, RU_TEENS[remainder - 10]);
        } else {
            if (tens > 0) appendWord(result, RU_TENS[tens]);
            if (ones > 0) appendWord(result, feminine ? RU_ONES_F[ones] : RU_ONES_M[ones]);
        }
        return result.toString();
    }

    // Function 7: the right form of "тысяча" (1 тысяча, 2 тысячи, 5 тысяч, 11 тысяч, 21 тысяча)
    private static String ruThousandWord(int n) {
        int lastTwo = n % 100;
        int last = n % 10;
        if (lastTwo >= 11 && lastTwo <= 14) return "тысяч";
        if (last == 1) return "тысяча";
        if (last >= 2 && last <= 4) return "тысячи";
        return "тысяч";
    }

    // Function 8: Russian words for 0..1000000
    private static String ruConvert(int number) {
        if (number == 0) return "ноль";
        if (number == 1_000_000) return "один миллион";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) {
            appendWord(result, ruUpTo999(thousands, true) + " " + ruThousandWord(thousands));
        }
        if (remainder > 0) appendWord(result, ruUpTo999(remainder, false));
        return result.toString();
    }

    // ========================== COMMON METHOD ==========================

    // Function 9: chooses the right language
    public static String convert(int number, Language lang) {
        if (number < 0 || number > 1_000_000) {
            throw new IllegalArgumentException("0..1000000");
        }
        switch (lang) {
            case KYRGYZ:  return kyConvert(number);
            case ENGLISH: return enConvert(number);
            case RUSSIAN: return ruConvert(number);
            default:      return "";
        }
    }

    // ============================== MAIN ==============================

    // Function 10: menu, input, validation and output
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Тилди тандаңыз / Choose language / Выберите язык:");
        System.out.println("1 - Кыргызча");
        System.out.println("2 - English");
        System.out.println("3 - Русский");
        System.out.print("> ");

        Language lang;
        String choice = scanner.hasNext() ? scanner.next() : "";
        switch (choice) {
            case "1": lang = Language.KYRGYZ;  break;
            case "2": lang = Language.ENGLISH; break;
            case "3": lang = Language.RUSSIAN; break;
            default:
                System.out.println("Invalid choice / Туура эмес тандоо / Неверный выбор");
                scanner.close();
                return;
        }

        String prompt, rangeError, intError;
        switch (lang) {
            case KYRGYZ:
                prompt = "0дөн 1000000го чейинки санды киргизиңиз: ";
                rangeError = "Ката: 0дөн 1000000го чейинки гана сан киргизиңиз.";
                intError = "Ката: Бүтүн сан киргизиңиз.";
                break;
            case ENGLISH:
                prompt = "Enter a number from 0 to 1000000: ";
                rangeError = "Error: enter a number from 0 to 1000000 only.";
                intError = "Error: enter a whole number.";
                break;
            default:
                prompt = "Введите число от 0 до 1000000: ";
                rangeError = "Ошибка: введите число только от 0 до 1000000.";
                intError = "Ошибка: введите целое число.";
                break;
        }

        System.out.print(prompt);

        if (scanner.hasNextInt()) {
            int input = scanner.nextInt();
            if (input >= 0 && input <= 1_000_000) {
                System.out.println(convert(input, lang));
            } else {
                System.out.println(rangeError);
            }
        } else {
            System.out.println(intError);
        }

        scanner.close();
    }
}
