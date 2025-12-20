package com.sneha2;
import java.util.Scanner;

public class ProductandSum {
    public static void main(String[] args) {
        // Q : Subtract the Product and Sum of Digits of an Integer.

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        int prod = 1;

        while(num != 0 ){
            int digit = num % 10;
            sum = sum + digit;
            prod = prod * digit;
            num = num/10;
        }
        int res = prod - sum;
        System.out.println(res);
    }
}



// using functions
//import java.util.Scanner;
//
//class Solution {
//    public int subtractProductAndSum(int num) {
//        int sum = 0;
//        int prod = 1;
//
//        while (num != 0) {
//            int digit = num % 10;
//            sum = sum + digit;
//            prod = prod * digit;
//            num = num / 10;
//        }
//
//        return prod - sum;
//
//        public static void main(String[] args) {
//            Scanner sc = new Scanner(System.in);
//            int num = sc.nextInt();
//
//            Solution obj = new Solution();
//            int result = obj.subtractProductAndSum(num);
//
//            System.out.println(result);
//        }
//    }
