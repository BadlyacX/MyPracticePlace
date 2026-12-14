package com.mcu.javaProj__2026.freshmanyear.introduction_to_computers.repetitive_structure.final_exam.while_loop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> scores = new ArrayList<>();
        boolean ended = false;
        int count = 0;
        int total = 0;
        double average = 0;
        int max = 0, min = 101;
        int passed = 0;
        int a = 0, b = 0, c = 0, d = 0;

        while (!ended && count <= 3) {
            int score = sc.nextInt();
            if (score == -1) {
                ended = true;
                System.out.println("輸入資料結束!");
            } else if (score <= 100 && score >= 0) {
                if (score >= 60) passed++;
                if (score > max) max = score;
                if (score < min) min = score;
                if (score >= 90) {
                    a++;
                } else if (score >= 80) {
                    b++;
                } else if (score >= 70) {
                    c++;
                } else if (score >= 60) {
                    d++;
                }
                scores.add(score);
                total += score;
                average = (double) total / scores.size();
            } else {
                System.out.println("資料錯誤，必須是0至100之間的正整數，只有3次輸入的機會，現在是第"
                        + count + "次輸入機會，請重新輸入");
                count++;
            }
        }

        System.out.printf("最高分: %d, 最低分: %d, 平均: %.2f\n", max, min, average);
        System.out.printf("及格人數: %d, 不及格人數: %d", passed, scores.size() - passed);
        System.out.printf(
                """
                        \n
                        高於90分(含): %d
                        80~89分的人數: %d
                        70~79分的人數: %d
                        60~69分的人數: %d
                        60分以下的人數: %d
                        """
        , a, b, c, d, scores.size() - passed
        );
    }
}