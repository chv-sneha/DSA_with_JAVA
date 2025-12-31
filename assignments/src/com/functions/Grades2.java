package com.functions;
import java.util.*;

public class Grades2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of subjects:");
        int n = input.nextInt();
        float totalMarks = 0, percentage;
        System.out.println("Enter the marks of subjects:");
        for (int i = 0; i < n; i++) {
            totalMarks += input.nextFloat();
        }
        System.out.println("Total marks: " + totalMarks);
        percentage = totalMarks / n;
        System.out.println("Percentage: " + percentage);
        switch ((int) percentage / 10 ) {
            case 9:
                System.out.println("Grade : A+");
                break;
            case 8:
            case 7:
                System.out.println("Grade : A");
                break;
            case 6:
                System.out.println("Grade : B");
                break;
            case 5:
                System.out.println("Grade : C");
                break;
            default:
                System.out.println("Grade : D");
                break;
        }
    }
}
