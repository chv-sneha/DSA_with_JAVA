package com.sneha;
import java.util.Scanner;

public class LargestOfTwo {
    public static void main(String[] args) {
        // Q ; Take 2 numbers as input and print the largest number.
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        if(num1>num2){
            System.out.println("Num1 is largest");
        }else{
            System.out.println("Num2 is largest");
        }
    }
}
