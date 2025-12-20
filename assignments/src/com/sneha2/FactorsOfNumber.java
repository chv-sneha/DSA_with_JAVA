package com.sneha2;
import java.util.Scanner;


public class FactorsOfNumber {
    public static void main(String[] args) {
        // Q : Input a number and print all the factors of that number (use loops).

        // num i is a factor of n if
        //    n % i == 0
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for( int i = 1; i < num ; i++){
            if( num % i == 0 ){
                System.out.println(i);
            }
        }
    }
}
