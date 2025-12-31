package com.functions;
import java.util.Scanner;

// Define two methods to print the maximum and the minimum number respectively
// among three numbers entered by the user.

public class MaxMin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();
        System.out.println(Maximum(n1,n2,n3));
        System.out.println(Minimum(n1,n2,n3));
    }
    public static int Maximum(int a, int b , int c){
        int max = a;
        if( b > max ){
            max = b;
        }
        if( c > max ){
            max = c;
        }

        return max;
    }

    public static int Minimum(int a, int b , int c){
        int min = a;
        if( b < min ){
            min = b;
        }
        if( c < min ){
            min = c;
        }

        return min;
    }
}