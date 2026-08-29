package string.assigment_problems;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        String str1 = s1.replaceAll("\\s", "").toLowerCase();
        String str2 = s2.replaceAll("\\s", "").toLowerCase();
        if (str1.length() != str2.length()) return false;
        char[] a1 = str1.toCharArray();
        char[] a2 = str2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        return Arrays.equals(a1, a2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String first = scanner.nextLine();
        System.out.print("Enter second string: ");
        String second = scanner.nextLine();

        if (isAnagram(first, second)) {
            System.out.println("\"" + first + "\" and \"" + second + "\" are Anagrams.");
        } else {
            System.out.println("\"" + first + "\" and \"" + second + "\" are NOT Anagrams.");
        }
        scanner.close();
    }
}