# Project: Number to Words Converter

![Game Image](/images/images.png)

## Prepared By: Nuran Kydyrov (SCA-25A)

## Contents
- [Presentation](#presentation-link)
- [Video](#video-link)
- [Description](#description)
- [Algorithms](#algorithms)
- [Code I Learned for the First Time](#this-is-a-code-i-learned-first-time)
- [Screenshots](#screenshots)
- [Tests](#tests)
- [Conclusion](#conclusion)

### Presentation Link

Click [here](https://docs.google.com/presentation/d/1HbIE7ez2wrTPGRfTr-desQX4x_hLLBGo/edit?slide=id.p1#slide=id.p1) to open my presentation.

### Video Link

Click [here]([https://youtu.be/YOUR_VIDEO_ID](https://drive.google.com/file/d/1_xpNQ_lR-_MEiRA1B63tpdk1PqDe-TAV/view?usp=sharing)) to watch the demo video.

### Description

This **project** is about converting numbers (from **0 to 1,000,000**) into words in three languages: **Kyrgyz, English, and Russian**.

This program is written with
> Java.

### Algorithms

The program uses modular decomposition and consists of **10 functions grouped into 6 logical blocks**:
1. **Number Decomposition (`/` and `%` operators):** Divides the input number into thousands, hundreds, tens, and ones.
2. **Array-Based Dictionaries:** Maps numeric indices directly to words (`KY_ONES`, `EN_TENS`, `RU_HUNDREDS`, etc.) for instant lookup.
3. **Language-Specific Grammar Rules:**
    - **Kyrgyz:** Omits *"бир"* before *"жүз"* (100) and *"миң"* (1000).
    - **English:** Uses a single array (`EN_ONES`) for `1..19` and hyphens for compound numbers (`21..99`, e.g., `twenty-three`).
    - **Russian:** Distinguishes grammatical gender for thousands (`одна тысяча`, `две тысячи`) and selects the correct noun declension (`тысяча`, `тысячи`, `тысяч`) via `ruThousandWord()`.
4. **Input & Range Validation:** Verifies integer type via `Scanner.hasNextInt()` and enforces the `0..1,000,000` range.

### This is a code I learned first time

In this project, I learned and applied `enum`, `switch`, and `throw new` for the first time:

```java

enum Language { KYRGYZ, ENGLISH, RUSSIAN }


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
```

### Screenshots

![Game Image](/images/0.png)

#### Language Selection & Kyrgyz Output
![Kyrgyz Demo](/images/1.png)

#### English Output
![English Demo](/images/2.png)

#### Russian Output & Validation
![Russian Demo](/images/3.png)

![valid Demo](/images/error.png)

### Tests

| # | Language | Input | Expected Output | Actual Output | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Kyrgyz | `0` | нөл | нөл | Passed |
| 2 | Kyrgyz | `123456` | жүз жыйырма үч миң төрт жүз элүү алты | жүз жыйырма үч миң төрт жүз элүү алты | Passed |
| 3 | English | `19` | nineteen | nineteen | Passed |
| 4 | English | `1000000` | one million | one million | Passed |
| 5 | Russian | `15000` | пятнадцать тысяч | пятнадцать тысяч | Passed |
| 6 | Russian | `21000` | двадцать одна тысяча | двадцать одна тысяча | Passed |
| 7 | Russian | `2345` | две тысячи триста сорок пять | две тысячи триста сорок пять | Passed |
| 8 | Any | `1000001` | Range error message | Range error message | Passed |
| 9 | Any | `abc` | Integer error message | Integer error message | Passed |

### Conclusion

This project successfully converts numbers from `0` to `1,000,000` into words across Kyrgyz, English, and Russian. Splitting the logic into 10 single-responsibility functions and using the `appendWord` helper eliminated code duplication and kept the codebase clean. Working with `enum`, `switch`, and `throw new` made the program safer and easier to maintain. Future improvements include adding support for numbers above one million and decimal fractions.
