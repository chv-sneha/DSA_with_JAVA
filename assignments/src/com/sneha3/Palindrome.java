package com.sneha3;

public class Palindrome {
    // Find if a number is palindrome or not
    public static void main(String[] args) {
        int num = 1001;
        int temp = num;
        int rev = 0;

        while(num > 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        if(temp == rev){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }

    }
}
