package com.sneha4;
import java.util.Scanner;

public class AverageMarks {
    public static void main(String[] args) {
        // Calculate Average Marks
        Scanner input = new Scanner(System.in);
        int numOfSubjects = input.nextInt();
        float sum = 0;
        for( int i=1 ; i <= numOfSubjects ; i++ ) {
            System.out.println("Enter the marks of subject" + i );
            sum += input.nextFloat();
        }
        float avg =  sum/numOfSubjects;
        System.out.println("The average marks is " + avg);

        input.close();

    }
}
