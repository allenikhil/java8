package com.java11.classes;

public class Java11CodeForStringReverser {

	public static String reverseString(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

     // Convert the string to an IntStream of character codes
        // and reduce it by prepending each character to an accumulating StringBuilder
        return str.chars()
                  .mapToObj(c -> (char) c) // Convert int to char
                  .reduce(new StringBuilder(), 
                          (sb, c) -> sb.insert(0, c), // Prepend character
                          StringBuilder::append) // Combiner for parallel streams (not strictly needed for single string)
                  .toString();
    }

    public static void main(String[] args) {
        String originalString = "Hello World";
        String reversedString = reverseString(originalString);
        System.out.println("Original String: " + originalString);
        System.out.println("Reversed String: " + reversedString);

        String emptyString = "";
        String reversedEmpty = reverseString(emptyString);
        System.out.println("Original Empty String: '" + emptyString + "'");
        System.out.println("Reversed Empty String: '" + reversedEmpty + "'");

        String nullString = null;
        String reversedNull = reverseString(nullString);
        System.out.println("Original Null String: " + nullString);
        System.out.println("Reversed Null String: " + reversedNull);
    }

}
