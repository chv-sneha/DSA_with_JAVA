package com.functions;
import java.util.Scanner;
// Write a function that returns all prime numbers between two given numbers.

public class PrimeNumBetweenTwoNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1=input.nextInt();
        int n2=input.nextInt();
        countPrimes(n1,n2);
    }
    public static void countPrimes(int a, int b){
        for(int i=a;i<=b;i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2 ; i<= Math.sqrt(n); i++){
            if( n % i == 0){
                return false;
            }
        }
        return true;
    }
}
