package com.functions;
import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        System.out.println(grades(marks));
        sc.close();
    }

    public static String grades(int marks) {

        if (marks < 0 || marks > 100) {
            return "Invalid Marks";
        } else if (marks >= 91) {
            return "AA";
        } else if (marks >= 81) {
            return "AB";
        } else if (marks >= 71) {
            return "BB";
        } else if (marks >= 61) {
            return "BC";
        } else if (marks >= 51) {
            return "CD";
        } else if (marks >= 41) {
            return "DD";
        } else {
            return "Fail";
        }
    }
}
