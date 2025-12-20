package com.sneha4;
import java.util.Scanner;

public class InvestmentValue {
    // Future Investment Value
    // FV=PV*(1+r)^n
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of your present investment value: ");
        double pv = input.nextDouble();
        System.out.println("Enter the rate of your present investment value: ");
        double rate = input.nextDouble()/100;
        System.out.println("Enter the value of n: ");
        double n = input.nextDouble();

        double fv = pv *( Math.pow(( 1 + rate ), n ));
        System.out.println("The investment value is: " + fv);

        input.close();
    }
}
