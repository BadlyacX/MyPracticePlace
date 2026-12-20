package com.mcu.javaProj__2026.freshmanyear.programming_course.final_exam;

import java.util.Scanner;

public class MinAndMax_funcVer {
    static String func(int[] a, int n) {
        // TODO
        int min = a[0], max = a[0];

        for (int i = 1; i <= n - 1; i++) {
            if (a[i] > max) max = a[i];
            if (a[i] < min) min = a[i];
        }

        return "[" + min + "," + max + "]";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[1000];
        int n = 0;
        while (true) {
            int v = sc.nextInt();
            if (v == 0) break;
            a[n++] = v;
        }
        System.out.println(func(a, n));
    }
}