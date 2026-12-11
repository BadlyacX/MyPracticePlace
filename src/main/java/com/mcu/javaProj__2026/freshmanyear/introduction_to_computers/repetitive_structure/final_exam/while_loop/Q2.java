package com.mcu.javaProj__2026.freshmanyear.introduction_to_computers.repetitive_structure.final_exam.while_loop;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isPrime = true;

        int i = 2;
        while (isPrime && i * i <= n) {
            if (n % i == 0) {
                isPrime = false;
            }
            i++;
        }

        System.out.println(isPrime ? "此數是質數" : "此數不是質數");
    }
}