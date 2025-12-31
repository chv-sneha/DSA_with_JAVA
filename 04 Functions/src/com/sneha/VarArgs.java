package com.sneha;
import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(1,2,3,4,5,5,5);    // as many as u wish
        demo(10,20, "sneha", "yasmitha", "mamatha"); // varargs should be at last only
    }

    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo(int a, int b , String ...v){
        System.out.println(Arrays.toString(v));
    }

}
