package com.mcu.javaProj__2026.freshmanyear.introduction_to_computers.repetitive_structure.final_exam.for_loop;

public class Q3 {
    public static void main(String[] args) {
        for (int i = 9; i >= 3; i-=3) {
            for (int j = 2; j <= 8; j+=2) {
                System.out.print(i + "x" + j + "=" + i * j + "\t");
            }
            System.out.println();
        }
    }
}
