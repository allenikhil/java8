package com.java8.classes;



public class Java8CodeForFirstUniqueCharAscii {
    public static Character firstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) return null;

        int[] freq = new int[256]; // ASCII
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }
        return null;
    }

    public static void main(String[] args) {
    	System.out.println(firstNonRepeatingChar("swiss"));      // w
        System.out.println(firstNonRepeatingChar("aabbcc"));     // null
        System.out.println(firstNonRepeatingChar("leetcode"));   // l
    }
}
