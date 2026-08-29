package string.class_problems;

import java.util.Scanner;

public class ReverseString {
    public static String reverse(String str) {
        if (str == null) return null;
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to reverse: ");
        String input = scanner.nextLine();
        System.out.println("Reversed string: " + reverse(input));
        scanner.close();
    }
}