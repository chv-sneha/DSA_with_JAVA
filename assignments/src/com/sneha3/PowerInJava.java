package com.sneha3;
import java.util.Scanner;

public class PowerInJava {
    public static void main(String[] args) {
        // Q : Power In Java
        Scanner sc = new Scanner(System.in);
        float a =  sc.nextFloat();
        float b =  sc.nextFloat();

//        float power = (float) (Math.pow(a,b));
//        System.out.println("The power is " + power);

        // base and exponent
        float res = 1;
        for(int i = 1; i <= b; i++) {
            res = res * a;
        }
        System.out.println(res);

    }
}
