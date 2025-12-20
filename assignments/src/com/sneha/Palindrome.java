package com.sneha;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        // Q : To find out whether the given String is Palindrome or not.
        Scanner sc = new Scanner(System.in);
        // using loops

//        String name = sc.nextLine();
//        String name = "madam";
//        String original = name;
//        String reverse = "";
//        for( int i=name.length()-1 ; i>=0 ; i--){
//            reverse = reverse + name.charAt(i);
//        }
//
//        if(original.equals(reverse)){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not a palindrome");
//        }


        String str = sc.nextLine();
        char[] arr = str.toCharArray();
        int left = 0, right = arr.length - 1;

        boolean isPalindrome = true;

        while (left < right) {
            if (arr[left] != arr[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");






    }
}
