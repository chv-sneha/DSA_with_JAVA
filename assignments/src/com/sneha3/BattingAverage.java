package com.sneha3;
import java.util.Scanner;

public class BattingAverage {
    // Calculate Batting Average
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float numberOfRuns = sc.nextFloat();
        float numOfOut = sc.nextFloat();
        float battingScore = 0 ;
        // if numOfOut == 0 it throws an arthimeticException
        if( numOfOut == 0 ){
            System.out.println("invalid batting average is undefined");
        }else{
            battingScore = (numberOfRuns/ numOfOut);
            System.out.println(battingScore);
        }
    }
}
