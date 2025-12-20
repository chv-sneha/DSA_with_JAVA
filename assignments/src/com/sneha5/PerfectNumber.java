package com.sneha5;
import java.util.Scanner;

public class PerfectNumber {
    // Perfect Number In Java
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int sum= 0;
        for(int i = 1; i <= n/2 ; i++){
            if( n % i == 0){
                sum += i;
            }
        }
        if(sum == n){
            System.out.println("perfect number");
        }else{
            System.out.println("not perfect number");
        }

    }
}


