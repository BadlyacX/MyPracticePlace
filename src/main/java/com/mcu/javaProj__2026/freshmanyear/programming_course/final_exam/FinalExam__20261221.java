package com.mcu.javaProj__2026.freshmanyear.programming_course.final_exam;

import java.util.Arrays;
import java.util.Scanner;

public class FinalExam__20261221 {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("請輸入整數個數 n（正整數）> ");
        int n = keyboard.nextInt();
        while (n <= 0) {
            System.out.print("個數必須大於 0，請重新輸入> ");
            n = keyboard.nextInt();
        }

        System.out.println("請輸入 " + n + " 個整數，以空格或換行分隔。");
        int[] numbers = readInts(keyboard, n);
        System.out.println("輸入陣列 = " + arraystoString(numbers));
        System.out.println("最小值 = " + min(numbers));
        System.out.println("最大值 = " + max(numbers));

        int[] result = maxMin(numbers);
        System.out.println("同時取得最大值 " + result[0] + "、最小值 " + result[1]);
        System.out.println("偶數總和 = " + sumEven(numbers));

        keyboard.nextLine(); // 略過最後一個整數所在行的剩餘內容
        System.out.print("請輸入一行字串> ");
        String text = keyboard.nextLine();
        String reversed = reverse(text);
        System.out.println("反轉字串 = " + reversed);
    }

    public static int[] readInts(Scanner sc, int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static String arraystoString(int[] numbers) {
        return Arrays.toString(numbers);
    }

    public static int min(int[] numbers) {
        int min = numbers[0];
        for (int i : numbers) {
            if (i < min) min = i;
        }
        return min;
    }

    public static int max(int[] numbers) {
        int max = numbers[0];
        for (int i : numbers) {
            if (i > max) max = i;
        }
        return max;
    }

    public static int[] maxMin(int[] numbers) {
        return new int[]{max(numbers), min(numbers)};
    }

    public static int sumEven(int[] numbers) {
        int sum = 0;
        for (int i : numbers) {
            if (i % 2 == 0) sum += i;
        }
        return sum;
    }

    public static String reverse(String str) {
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();
    }
}

/* 輸出範例如下：
 *
請輸入整數個數 n（正整數）> 5
請輸入 5 個整數，以空格或換行分隔。
 45 88 99 100 30
輸入陣列 = [45, 88, 99, 100, 30]
最小值 = 30
最大值 = 100
同時取得最大值 100、最小值 30
偶數總和 = 218
請輸入一行字串> _
反轉字串 = edcba54321
 *
 *
 */