package com.sneha2;
import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            int n = sc.nextInt();
            if(n==0){
                break;
            }
            int sum = 0;
            while( n > 0 ){
                int digit = n % 10;
                sum = sum + digit ;
                n = n/ 10;
            }
            System.out.println(sum);
        }
    }
}
