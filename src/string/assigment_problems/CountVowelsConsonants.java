package string.assigment_problems;

import java.util.Scanner;

public class CountVowelsConsonants {
    public static void countVowelsAndConsonants(String str) {
        if (str == null) {
            System.out.println("Input is null.");
            return;
        }
        int vowels = 0;
        int consonants = 0;
        String lowerStr = str.toLowerCase();

        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        countVowelsAndConsonants(input);
        scanner.close();
    }
}
