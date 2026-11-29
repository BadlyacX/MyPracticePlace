package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.easy;

import java.util.Scanner;

public class FourDigitBinaryToDecimal_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decimal = 0;

        String binary = sc.nextLine();
        for (char bit : binary.toCharArray()) {
            decimal = decimal * 2 + (bit - '0');
        }

        System.out.println(binary + " = " + decimal);
    }
}