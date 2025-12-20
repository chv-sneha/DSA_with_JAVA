package com.sneha1;
import java.util.Scanner;

public class Volume {
    public static void main(String[] args) {
        /*
              Volume Of Cone Java Program
              Volume Of Prism
              Volume Of Cylinder
              Volume Of Sphere
              Volume Of Pyramid
              Curved Surface Area Of Cylinder
              Total Surface Area Of Cube
         */

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose an option:");
        System.out.println("1. Volume of Cone");
        System.out.println("2. Volume of Prism");
        System.out.println("3. Volume of Cylinder");
        System.out.println("4. Volume of Sphere");
        System.out.println("5. Volume of Pyramid");
        System.out.println("6. Curved Surface Area of Cylinder");
        System.out.println("7. Total Surface Area of Cube");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                // Volume of Cone = (1/3) * π * r^2 * h
                System.out.print("Enter radius: ");
                double r1 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h1 = sc.nextDouble();
                double coneVolume = (Math.PI * r1 * r1 * h1) / 3;
                System.out.println("Volume of Cone = " + coneVolume);
                break;

            case 2:
                // Volume of Prism = Base Area * Height
                System.out.print("Enter base area: ");
                double baseArea = sc.nextDouble();
                System.out.print("Enter height: ");
                double prismHeight = sc.nextDouble();
                double prismVolume = baseArea * prismHeight;
                System.out.println("Volume of Prism = " + prismVolume);
                break;

            case 3:
                // Volume of Cylinder = π * r^2 * h
                System.out.print("Enter radius: ");
                double r2 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h2 = sc.nextDouble();
                double cylinderVolume = Math.PI * r2 * r2 * h2;
                System.out.println("Volume of Cylinder = " + cylinderVolume);
                break;

            case 4:
                // Volume of Sphere = (4/3) * π * r^3
                System.out.print("Enter radius: ");
                double r3 = sc.nextDouble();
                double sphereVolume = (4.0 / 3.0) * Math.PI * r3 * r3 * r3;
                System.out.println("Volume of Sphere = " + sphereVolume);
                break;

            case 5:
                // Volume of Pyramid = (1/3) * Base Area * Height
                System.out.print("Enter base area: ");
                double bArea = sc.nextDouble();
                System.out.print("Enter height: ");
                double pHeight = sc.nextDouble();
                double pyramidVolume = (bArea * pHeight) / 3.0;
                System.out.println("Volume of Pyramid = " + pyramidVolume);
                break;

            case 6:
                // CSA of Cylinder = 2 * π * r * h
                System.out.print("Enter radius: ");
                double r4 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h4 = sc.nextDouble();
                double csaCylinder = 2 * Math.PI * r4 * h4;
                System.out.println("Curved Surface Area of Cylinder = " + csaCylinder);
                break;

            case 7:
                // Total Surface Area of Cube = 6 * a^2
                System.out.print("Enter side: ");
                double a = sc.nextDouble();
                double tsaCube = 6 * a * a;
                System.out.println("Total Surface Area of Cube = " + tsaCube);
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

}
