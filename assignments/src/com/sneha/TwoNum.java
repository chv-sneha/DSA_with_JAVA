package com.sneha;
import java.util.Scanner;

public class TwoNum {
    public static void main(String[] args) {
        // Q ; Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        char op = sc.next().trim().charAt(0);
        if(op=='+'){
            System.out.println(num1+num2);
        }
        if(op=='-'){
            System.out.println(num1-num2);
        }
        if(op=='*'){
            System.out.println(num1*num2);
        }
        if(op=='/'){
            System.out.println(num1/num2);
        }
    }
}
