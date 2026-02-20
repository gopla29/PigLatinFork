package org.example;

public class Solution {

    public static String solution(String input) {
        //STEP 1: splitting text to sentences
        StringBuilder result = new StringBuilder();
        StringBuilder buffer = new StringBuilder();

        /** [Gosia's review comments]
         * These are not all the punctuation marks that should be considered. See the new test cases for more examples.
         * */
        for (char c : input.toCharArray()) {
            if (",.!?".indexOf(c) != -1) {
                String translated = translateSentence(buffer.toString()).stripTrailing();
                result.append(translated);
                result.append(c); // keep punctuation
                buffer.setLength(0);
            } else {
                buffer.append(c);
            }
        }
        result.append(translateSentence(buffer.toString().strip()));
        System.out.println(result);

        return result.toString().trim();
    }

    public static String translateSentence(String sentence) {
        StringBuilder translatedSentence = new StringBuilder();

        String[] parts = sentence.split("\\s");//words
        /*
        case1: start with vowel
        case2: start with consonants
        case3: start with any other symbol which is not an alphabet letter
        */
        for (String word : parts) {
            if (word != null && !word.isEmpty()) {

                char c = word.charAt(0);

                if (Character.isAlphabetic(c)) {

                    if (isVowel(c)) {
                        translatedSentence.append(translateWordThatStartsWithVowel(word));
                    } else if (!isVowel(c)) {
                        translatedSentence.append(translateWordThatStartsWithConsonant(word));
                    } else if (Character.isWhitespace(c)) {
                        String s = translatedSentence.toString().trim() + word;
                        translatedSentence.append(s);
                    }

                } else {
                    translatedSentence.append(word).append(" ");
                }
            }
            if (word == null || word.isEmpty()) {
            translatedSentence.append(" ");
            }
        }
        return translatedSentence.toString();
    }

    public static boolean isVowel(char letter) {
        // Convert letter to lowercase to handle both upper and lower case
        letter = Character.toLowerCase(letter);
        return letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u' || letter == 'y';
        /** [Gosia's review comments]
         * This is a bit lengthy. Consider using a Set of vowels instead of a long if-else statement.
         * */
    }

    public static StringBuilder translateWordThatStartsWithVowel(String word) {
        StringBuilder translation = new StringBuilder();
        return translation.append(word).append("-").append("way").append(" ");// word + "-way "
    }

    public static StringBuilder translateWordThatStartsWithConsonant(String word) {
        StringBuilder translation = new StringBuilder();
        StringBuilder consonants = new StringBuilder();
        String remainder = "";

        //collecting all consonants
        for (int i = 0; i < word.length(); i++) {
            if (!isVowel(word.charAt(i))) {
                consonants.append(word.charAt(i));
            } else {
                remainder = word.substring(i);
                break;
            }
        }
        //combine all parts of translation altogether
        return translation.append(remainder).append("-").append(consonants).append("ay").append(" ");
    }
}





