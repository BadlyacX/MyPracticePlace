package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.medium;

import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            // TODO: print YES or NO
            boolean isPrime = n >= 2;

            for (long i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            System.out.println(isPrime ? "YES" : "NO");
        }
    }
}
