package org.example;

public class Solution {
    public static String solution(String Input) {
        // Please write your code here.

        String[] parts = Input.split("\\s");
        StringBuilder result = new StringBuilder();

        for (String word : parts) {
            char c = word.charAt(0);
            String translation;

            if(isVowel(c)){
                translation = word + "-" + "way" + " ";
                result.append(translation);

            } else {
                String start = word.substring(1);
                translation = start + "-" + c + "ay" + " ";
                result.append(translation);
            }

            // code block to be executed
        }

        System.out.println(result);
        return result.toString().trim();

    }

    public static boolean isVowel(char letter) {
        // Convert letter to lowercase to handle both upper and lower case
        letter = Character.toLowerCase(letter);
        return letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u';
    }

    public static void main(String[] args){

        Solution.solution("Pig Latin is used in schools to teach language constructs. It's helpful for people to learn new things!");

    }



}