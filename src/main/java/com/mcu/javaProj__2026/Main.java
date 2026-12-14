package com.mcu.javaProj__2026;

import java.io.IOException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try {
            Process process = Runtime.getRuntime().exec(new String[] { "cmd", "/k", "taskkill /F /IM Simple_IDE_v2_41.exe"});
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        // just an idea to shut down the IDE made by my teacher
    }
}
