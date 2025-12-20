package com.sneha3;
import java.util.Scanner;

public class Depreciation {
    // Calculate Depreciation of Value
    // depreciation value : ( asset cost - salvage cost )/ useful life
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the asset Cost: ");
        float assetCost = sc.nextFloat();
        System.out.println(" Enter the Salvage Cost: ");
        float salvageCost = sc.nextFloat();
        System.out.println(" Enter the useful life: ");
        float usefulLife = sc.nextFloat();

        float depreciation = ( assetCost - salvageCost ) / ( usefulLife );
        System.out.println(depreciation);

    }

}
