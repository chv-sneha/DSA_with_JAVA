package com.sneha5;

public class SumOfDigits {
    // Sum Of A Digits Of Number
    public static void main(String[] args) {
        int num = 256;
        int sum = 0;

        while(num!=0){
            sum += num % 10;
            num /= 10;
        }
        System.out.println(sum);
    }
}
