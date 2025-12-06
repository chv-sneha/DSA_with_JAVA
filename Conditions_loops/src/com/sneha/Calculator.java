package com.sneha;
import java.util.Scanner;

// Q : take input from user until he clicks on x / X
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int res = 0;
        while(true){
            System.out.println("Enter the operand:");
            char op = sc.next().trim().charAt(0);
            if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%'){
                System.out.print("Enter two numbers :");
                int a = sc.nextInt();
                int b = sc.nextInt();
                if(op == '+'){
                    res = a + b;
                }
                if(op == '-'){
                    res = a - b;
                }
                if(op == '*'){
                    res = a * b;
                }
                if(op == '/'){
                    if(b!=0) {
                        res = a / b;
                    }
                }
                if(op == '%'){
                    res = a % b;
                }
            } else if ( op == 'x' || op =='X' ) {
                break;
            }else {
                System.out.println("Invalid, try again ");
            }
            System.out.println(res);
        }
    }
}
