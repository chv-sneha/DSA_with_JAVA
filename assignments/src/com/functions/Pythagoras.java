package com.functions;
import java.util.*;

// Write a function to check if a given triplet is a Pythagorean triplet or not.
// (A Pythagorean triplet is when the sum of the square of two numbers is equal to
// the square of the third number).

public class Pythagoras {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        System.out.println(CheckPythagorousTriplet(a,b,c));
    }
    public static boolean CheckPythagorousTriplet(int a, int b, int c){
        int largest = Math.max(a, Math.max(b,c));
        if(largest == a){
            return a*a == b*b + c*c;
        }else if ( largest == b ){
            return b*b == a*a + c*c;
        }else{
            return c*c == a*a + b*b;
        }
    }
}
