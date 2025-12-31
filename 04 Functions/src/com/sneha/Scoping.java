package com.sneha;

public class Scoping {

    static int num = 10;   // class-level variable

    public static void main(String[] args) {
        System.out.println(num);  // 10
        demo();
        System.out.println(num);
    }

    static void demo() {
        int a = 19;   // local to demo()
        num = 89;     // allowed (class-level variable)
    }
}
