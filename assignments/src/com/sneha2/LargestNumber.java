package com.sneha2;
import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        // Q : Take integer inputs till the user enters 0 and print the largest number from all.

        Scanner sc = new Scanner(System.in);
        int largest = 0;
//        int largest = Integer.MIN_VALUE;

        while(true){
            int n = sc.nextInt();
            if(n==0){
                break;
            }
            if (n > largest) {
                largest = n;
            }
        }

        System.out.println("Largest number = " + largest);


    }
}
