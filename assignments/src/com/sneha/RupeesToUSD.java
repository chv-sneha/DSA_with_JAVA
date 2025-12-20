package com.sneha;
import java.util.Scanner;


public class RupeesToUSD {
    public static void main(String[] args) {
        // Q : Input currency in rupees and output in USD.
        Scanner sc = new Scanner(System.in);
        int rupees = sc.nextInt();
        double rate =  83.20;   //current rate
        double usd = rupees / rate;
        System.out.println(usd);

    }
}
