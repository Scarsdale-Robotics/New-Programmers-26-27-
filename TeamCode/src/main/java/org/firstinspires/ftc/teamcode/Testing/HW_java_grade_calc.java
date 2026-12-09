package org.firstinspires.ftc.teamcode.Testing;

import java.util.List;
import java.util.Scanner;

public class HW_java_grade_calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double d = sc.nextDouble();
        double h = sc.nextDouble();
        double t = sc.nextDouble();
        int[] tests = new int[n];
        double avg = 0;
        for (int i = 0; i < n; i++) {
            int score = sc.nextInt();
            tests[i] = score;
            avg += score;
        }
        avg /= n;
        System.out.println(h * d + t * avg);
        if (avg >= 90) {
            System.out.println("A");
        } else if (avg >= 80) {
            System.out.println("B");
        } else if (avg >= 70) {
            System.out.println("C");
        } else if (avg >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }

        if (avg >= 70) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
