package com.sneha4;
import java.util.Scanner;

public class HcfOfTwo {
    // HCF Of Two Numbers Program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int n1 = input.nextInt();
        System.out.println("Enter the second number: ");
        int n2 = input.nextInt();

        // Euclied approach
//        while(n2!=0){
//            int rem = n1 % n2;
//            n1 = n2;
//            n2 = rem;
//        }
//        System.out.println(n1);

        int hcf = 1;
        for(int i=1 ; i<=Math.min(n1,n2) ; i++ ){
            if( n1%i==0 && n2%i==0 ){
                hcf=i;
            }
        }
        System.out.println(hcf);
    }
}
