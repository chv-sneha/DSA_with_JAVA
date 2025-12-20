package com.sneha4;
import java.util.Scanner;

public class ArmstrongNumber {
    // Armstrong Number In Java
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = input.nextInt();

        int noOfDigits = String.valueOf(num).length();
        int sum = 0;
        int original = num;

        while(num>0){
            int digits = num % 10;
            sum += (int) Math.pow(digits, noOfDigits);
            num = num/10;
        }
        if(sum == original){
            System.out.println("amstrong");
        }else{
            System.out.println("not amstrong");
        }
    }
}
