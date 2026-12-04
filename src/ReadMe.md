# Project: Number to Words Converter

![Project Image](images/converter.png)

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

Click [here](YOUR_GOOGLE_SLIDES_LINK_HERE) to open my presentation.

### Video Link

Click [here](YOUR_VIDEO_LINK_HERE) to watch the demo video.

### Description

This **project** is a console application that converts numbers (from **0 to 1,000,000**) into words in three languages: **Kyrgyz, English, and Russian**.

This program is written with
> Java.

### Algorithms

The program is modularized into **10 functions across 6 logical groups**:
1. **Decomposition (`/` and `%`)**: Splits numbers into thousands, hundreds, tens, and ones.
2. **Dictionary Arrays**: Uses static arrays (`KY_ONES`, `EN_TENS`, `RU_HUNDREDS`, etc.) to map digits directly to words without excessive conditional statements.
3. **Grammatical Adaptation**: Handles language-specific rules such as omitting *"бир"* before *"жүз"*/*“миң”* in Kyrgyz, hyphenating compound numbers in English, and applying feminine forms (*"одна"*, *"две"*) and noun declensions (*"тысяча"*, *"тысячи"*, *"тысяч"*) in Russian.
4. **Input Validation**: Checks both data type (`hasNextInt()`) and range (`0..1,000,000`).

### This is a code I learned first time

In this project, I learned and used `enum`, `switch`, and `throw new` for the first time:

```java
// 1. Enum for strict language selection
enum Language { KYRGYZ, ENGLISH, RUSSIAN }

// 2. Throw new for exception handling & Switch for dispatching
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