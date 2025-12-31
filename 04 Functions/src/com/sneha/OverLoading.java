package com.sneha;

public class OverLoading {
    public static void main(String[] args) {
        int ans = sum(2,3);
        int res = sum(2,4,56);
        System.out.println(ans);
        System.out.println(res);

    }
    // same method name but different parameters

    static int sum(int a, int b){
        return a+b;
    }

    static int sum(int a, int b, int c){
        return a+b+c;
    }
}
