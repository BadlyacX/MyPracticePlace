package com.mcu.javaProj__2026.freshmanyear.introduction_to_computers.repetitive_structure.final_exam.for_loop;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = 0;
        String s = "the";
        String input = sc.nextLine();
        String[] inputArr = input.split(" ");

        for (String str : inputArr) {
            if (str.equals(s)) c++;
        }

        System.out.println("此字串有"+ c + "個the");
    }
}
