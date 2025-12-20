package com.sneha3;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        // Q : Factorial Program In Java
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        long fact = 1;
        if(num == 0){
            System.out.println("0! is 1");
        }
        for(int i = 1; i <= num; i++){
            fact = fact * i;
        }
        System.out.println(fact);


    }
}
