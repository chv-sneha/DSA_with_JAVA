package com.sneha4;
import java.util.Scanner;

public class SumOfNnumbers {
    // Sum Of N Numbers
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n =  input.nextInt();
        int sum = 0;
        for(int i =0 ; i<n; i++){
            System.out.println("Enter number " + i);
            sum += input.nextInt();
        }
        System.out.println("The sum of  marks is " + sum);
    }
}
