package com.mcu.javaProj__2026.freshmanyear.programming_course.exercises;

import java.util.Scanner;

public class TestJava_20261130a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.print(String.join("   ", str.split("")));

//        StringBuilder sb = new StringBuilder();
//        for (char c : str.toCharArray()) {
//            sb.append(c).append("   ");
//        }
        // System.out.println(sb.toString().stripTrailing());
    }
}
// 42139
// 4   2   1   3   9
