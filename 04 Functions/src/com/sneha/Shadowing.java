package com.sneha;

public class Shadowing {
    static int x = 100;   // can be used all over
    // its assigned tstic because we have to use inside3 the static method

    public static void main(String[] args) {
        System.out.println(x);// 100

        int x;
//        System.out.println(x); // gives error
//        // scope will begin only when its value is intialized
        x= 90;
        System.out.println(x);  // 90
        fun();
    }

    static void fun() {
        System.out.println(x); // 100
    }


}
