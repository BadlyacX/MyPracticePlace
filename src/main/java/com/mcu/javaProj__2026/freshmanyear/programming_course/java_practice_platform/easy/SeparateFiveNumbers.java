package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.easy;

import java.util.Scanner;

public class SeparateFiveNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        System.out.print(String.join("   ",  n.split("")));
    }
}
