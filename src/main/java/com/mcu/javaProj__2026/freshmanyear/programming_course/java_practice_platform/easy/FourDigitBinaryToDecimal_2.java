package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.easy;

import java.util.Scanner;

public class FourDigitBinaryToDecimal_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decimal = 0;
        int[] weights = {8, 4, 2, 1};
        String binary = sc.nextLine();

        for (int i = 0; i < 4; i++) {
            decimal += (binary.charAt(i) - '0') * weights[i];
        }

        System.out.println(binary + " = " + decimal);
    }
}