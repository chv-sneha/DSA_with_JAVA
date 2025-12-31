package com.functions;
import java.util.Scanner;

// Define a method to find out if a number is prime or not.

public class PrimeNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        if (isPrime(num)) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not Prime number");
        }
    }

    public static boolean isPrime(int num) {
        for( int i = 2; i <= Math.sqrt(num) ; i++){      // i<= n/2
            if( num % i == 0){
                return false;
            }
        }
        return true;
    }
}

