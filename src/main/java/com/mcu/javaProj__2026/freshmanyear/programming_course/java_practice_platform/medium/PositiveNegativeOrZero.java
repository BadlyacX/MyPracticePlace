package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.medium;

import java.util.Scanner;

class CTest {
    void test(int n) {
        if (n > 0) {
            System.out.println("n=" + n + ", 此數為正數");
        } else if (n < 0) {
            System.out.println("n=" + n + ", 此數為負數");
        } else {
            System.out.println("n=" + n + ", 此數為 0");
        }
    }
}

public class PositiveNegativeOrZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CTest t = new CTest();
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) t.test(sc.nextInt());

    }
}
