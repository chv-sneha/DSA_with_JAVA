package com.sneha;
import java.util.Scanner;

public class StringExample {
    public static void main(String[] args) {
        String message = str();
        System.out.println(message);

        // with parameters

        Scanner sc = new Scanner(System.in);
        String  name = sc.nextLine();
        String res = str2(name);
        System.out.println(res);
    }

    public static String str(){
        String msg = "Hello";
        return msg;

    }
    // with arguments
    public static String str2(String s1){
        return s1;
    }
}
