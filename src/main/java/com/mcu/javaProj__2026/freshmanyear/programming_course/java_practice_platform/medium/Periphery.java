package com.mcu.javaProj__2026.freshmanyear.programming_course.java_practice_platform.medium;

import java.util.Scanner;

class CCircle {
    double pi = 3.14;
    double radius;

    void showPeriphery() {
        double periphery = this.radius * pi * 2;
        System.out.printf("periphery=%.2f", periphery);
    }
}

public class Periphery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CCircle cir1 = new CCircle();
        cir1.radius = sc.nextDouble();
        cir1.showPeriphery();

    }
}
