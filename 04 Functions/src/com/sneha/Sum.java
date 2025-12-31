package com.sneha;
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        int res = sum();
        System.out.println(res);

        int ans = sum2(10,20);
        System.out.println(ans);
    }

    // method for sum of two numbers
    public static int sum(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;
        return sum;
        // return means the function ends there
    }

    // method with parameters
    public static int sum2(int a , int b){
        int sum = a + b;
        return sum;
    }
}
