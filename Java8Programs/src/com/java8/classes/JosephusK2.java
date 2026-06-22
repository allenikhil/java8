package com.java8.classes;


import java.util.Scanner;

public class JosephusK2 {

    public static int josephusK2_formula(int n) {    // Method 1: Using the classic formula: survivor = 2 * (n - 2^floor(log2(n))) + 1
        if (n <= 0) return -1;
        int p = highestPowerOfTwoLE(n); // 2^floor(log2(n))
        return 2 * (n - p) + 1;
    }

    // Helper: largest power of two <= n
    private static int highestPowerOfTwoLE(int n) {
        // For n > 0, this finds 2^floor(log2(n))
        int p = 1;
        while (p << 1 <= n) {
            p <<= 1;
        }
        return p;
    }

    // Method 2: Bit-rotation trick (equivalent for k=2)
    // Move the most significant 1-bit to the least significant position.
    public static int josephusK2_rotate(int n) {
        if (n <= 0) return -1;
        int p = highestPowerOfTwoLE(n);
        int l = n - p;
        return (l << 1) + 1; // same as formula
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (number of people): ");
        int n = sc.nextInt();

        int survivor1 = josephusK2_formula(n);
        int survivor2 = josephusK2_rotate(n);

        System.out.println("Survivor (k=2) using formula: " + survivor1);
        System.out.println("Survivor (k=2) using rotate:  " + survivor2);

        // Quick demo:
        // For n=100 -> 73
        // For n=1 -> 1
        // For n=8 -> 1
        // For n=9 -> 3
    }
}
