package com.mcu.javaProj__2026.freshmanyear.introduction_to_computers.repetitive_structure.final_exam.for_loop;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int total = 0;

        int m2 = 0 , m5 = 0, m10 = 0;

        for (int i = a; i <= b; i++) {
            if (i % 2 == 0 && i % 5 != 0) {
                m2++;
                total += i;
            }
            if (i % 5 == 0 && i % 2 != 0) {
                m5++;
                total += i;
            }
            if (i % 10 == 0) {
                m10++;
                total += i;
            }
        }

        System.out.println(a + "與" + b + "之間所有被2或5整除的整數之和=" + total);
        System.out.println(a + "與" + b + "之間2的倍數有" + m2 + "個");
        System.out.println(a + "與" + b + "之間5的倍數有" + m5 + "個");
        System.out.println(a + "與" + b + "之間10的倍數有" + m10 + "個");
    }
}
