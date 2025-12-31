package com.functions;
import java.util.Scanner;

// Define a program to find out whether a given number is even or odd.


//public class EvenOdd {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        if(evenOdd(n)){
//            System.out.println("The number is even");
//        }else{
//            System.out.println("The number is not even");
//        }
//    }
//
//    public static boolean evenOdd(int num){
//       return num % 2 ==0 ;
//    }
//}

public class EvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n =  input.nextInt();
        System.out.println(evenOdd(n));

    }

    public static int evenOdd(int n){
        if( ( n|1 ) > 1){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
        return n;
    }
}

