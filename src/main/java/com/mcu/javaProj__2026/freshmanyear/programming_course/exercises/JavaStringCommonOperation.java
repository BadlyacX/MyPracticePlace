package com.mcu.javaProj__2026.freshmanyear.programming_course.exercises;

public class JavaStringCommonOperation {
    public static void main(String[] args) {
        String str1 = "  Hello, Java";
        String str2 = "Hello, Java";
        String str3 = "Hello, Python";

        System.out.println(str1.strip());
        System.out.println(str1.substring(2, 7));
        System.out.println(str1.charAt(7));
        System.out.println(str1.substring(9));
        System.out.println(str1.replace("Java", "Python"));
        System.out.println(str1.toLowerCase());
        System.out.println(str1.toUpperCase());
        System.out.println(str2.equals(str1));
        System.out.println(str2.equals(str1.strip()));
    }
}