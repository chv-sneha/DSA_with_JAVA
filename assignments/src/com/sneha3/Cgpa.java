package com.sneha3;
import java.util.Scanner;


public class Cgpa {
    // Calculate CGPA Java Program
    // cgpa = ( sum of grade points of subject ) / ( total number of subjects )
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print( "Enter the number of subjects: ");
        int n = sc.nextInt();
        float sum = 0;
        for(int i=1 ; i<=n ; i++){
            System.out.println("Enter the grade point of subject" + i );
            sum += sc.nextFloat();
        }
        float cgpa = sum/n;
        System.out.println(cgpa);
    }
}
