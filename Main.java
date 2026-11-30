import java.util.Scanner;

public class Main {

    enum Language { KYRGYZ, ENGLISH, RUSSIAN }
    //                       КЫРГЫЗЧА
    private static final String[] KY_ONES = {
            "", "бир", "эки", "үч", "төрт", "беш", "алты", "жети", "сегиз", "тогуз"
    };

    private static final String[] KY_TENS = {
            "", "он", "жыйырма", "отуз", "кырк", "элүү", "алтымыш", "жетимиш", "сексен", "токсон"
    };

    private static String kyUpTo999(int num) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int remainder = num % 100;
        int tens = remainder / 10;
        int ones = remainder % 10;

        if (hundreds > 0) {
            if (hundreds == 1) {
                result.append("жүз");
            } else {
                result.append(KY_ONES[hundreds]).append(" жүз");
            }
        }
        if (tens > 0) {
            if (result.length() > 0) result.append(" ");
            result.append(KY_TENS[tens]);
        }
        if (ones > 0) {
            if (result.length() > 0) result.append(" ");
            result.append(KY_ONES[ones]);
        }
        return result.toString();
    }

    private static String kyConvert(int number) {
        if (number == 0) return "нөл";
        if (number == 1_000_000) return "бир миллион";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) {
            if (thousands == 1) {
                result.append("миң");
            } else {
                result.append(kyUpTo999(thousands)).append(" миң");
            }
        }
        if (remainder > 0) {
            if (result.length() > 0) result.append(" ");
            result.append(kyUpTo999(remainder));
        }
        return result.toString();
    }
    //                        ENGLISH
    private static final String[] EN_ONES = {
            "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
            "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen",
            "seventeen", "eighteen", "nineteen"
    };

    private static final String[] EN_TENS = {
            "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    };

    private static String enUpTo999(int num) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int remainder = num % 100;

        if (hundreds > 0) {
            result.append(EN_ONES[hundreds]).append(" hundred");
        }

        if (remainder > 0) {
            if (result.length() > 0) result.append(" ");
            if (remainder < 20) {
                result.append(EN_ONES[remainder]);
            } else {
                result.append(EN_TENS[remainder / 10]);
                if (remainder % 10 > 0) {
                    result.append("-").append(EN_ONES[remainder % 10]);
                }
            }
        }
        return result.toString();
    }

    private static String enConvert(int number) {
        if (number == 0) return "zero";
        if (number == 1_000_000) return "one million";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) {
            result.append(enUpTo999(thousands)).append(" thousand");
        }
        if (remainder > 0) {
            if (result.length() > 0) result.append(" ");
            result.append(enUpTo999(remainder));
        }
        return result.toString();
    }
    //                        РУССКИЙ
    private static final String[] RU_ONES_M = {
            "", "один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"
    };

    // Женский род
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

    private static String ruUpTo999(int num, boolean feminine) {
        StringBuilder result = new StringBuilder();

        int hundreds = num / 100;
        int remainder = num % 100;
        int tens = remainder / 10;
        int ones = remainder % 10;

        if (hundreds > 0) {
            result.append(RU_HUNDREDS[hundreds]);
        }

        if (remainder >= 10 && remainder <= 19) {
            if (result.length() > 0) result.append(" ");
            result.append(RU_TEENS[remainder - 10]);
        } else {
            if (tens > 0) {
                if (result.length() > 0) result.append(" ");
                result.append(RU_TENS[tens]);
            }
            if (ones > 0) {
                if (result.length() > 0) result.append(" ");
                result.append(feminine ? RU_ONES_F[ones] : RU_ONES_M[ones]);
            }
        }
        return result.toString();
    }

    //1 тысяча, 2 тысячи, 5 тысяч, 11 тысяч, 21 тысяча
    private static String ruThousandWord(int n) {
        int lastTwo = n % 100;
        int last = n % 10;
        if (lastTwo >= 11 && lastTwo <= 14) return "тысяч";
        if (last == 1) return "тысяча";
        if (last >= 2 && last <= 4) return "тысячи";
        return "тысяч";
    }

    private static String ruConvert(int number) {
        if (number == 0) return "ноль";
        if (number == 1_000_000) return "один миллион";

        StringBuilder result = new StringBuilder();
        int thousands = number / 1000;
        int remainder = number % 1000;

        if (thousands > 0) {
            result.append(ruUpTo999(thousands, true))
                    .append(" ")
                    .append(ruThousandWord(thousands));
        }
        if (remainder > 0) {
            if (result.length() > 0) result.append(" ");
            result.append(ruUpTo999(remainder, false));
        }
        return result.toString();
    }
    //                   ОБЩИЙ МЕТОД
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
    //                         MAIN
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