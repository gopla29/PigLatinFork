package org.example;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solution {
    public static String solution(String input) {
        //STEP 1: splitting text to sentences
        String[] sentences = input.split("(?<=[.!?])\\s+");
        StringBuilder solution = new StringBuilder();

        //STEP 2: translate sentences one-by-one
        for (String sentence : sentences) {
            // Step A: Extract ending punctuation (if any)
            Matcher matcher = Pattern.compile("([.!?])$").matcher(sentence);
            String punctuation = "";
            String coreSentence = sentence;

            if (matcher.find()) {
                punctuation = matcher.group(1);
                coreSentence = sentence.substring(0, matcher.start());
            }

            // Step B: Translate sentence
            String translatedSentence = translateSentence(coreSentence);

            // Step C: Reattach punctuation
            solution.append(translatedSentence.trim().concat(punctuation).concat(" "));
        }

        return solution.toString().trim();
    }

    public static String translateSentence(String sentence) {
        StringBuilder translatedSentence = new StringBuilder();

        String[] parts = sentence.split("\\s");

        /*
        case1: start with vowel
        case2: start with consonants
        case3: start with any other symbol which is not an alphabet letter
        */
        for (String word: parts){
            if(Character.isAlphabetic(word.charAt(0))){
            if(isVowel(word.charAt(0))){
                translatedSentence.append(word).append("-").append("way").append(" ");
            }
            if(!isVowel(word.charAt(0))){
                StringBuilder consonants = new StringBuilder();
                String remainder = "";

                //collecting all consonants
                for (int i = 0; i < word.length(); i++) {
                    if(!isVowel(word.charAt(i))){
                        consonants.append(word.charAt(i));
                    } else {
                        remainder = word.substring(i);
                        break;
                    }
                }
                //combine all parts of translation altogether
                translatedSentence.append(remainder).append("-").append(consonants).append("ay").append(" ");

            }} else {
                translatedSentence.append(word).append(" ");
            }
        }

        return translatedSentence.toString();
    }

    public static boolean isVowel(char letter) {
        // Convert letter to lowercase to handle both upper and lower case
        letter = Character.toLowerCase(letter);
        return letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u' || letter == 'y';
    }

}





