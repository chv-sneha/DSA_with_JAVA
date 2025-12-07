package com.sneha;
import java.util.Scanner;

public class Nested_switch {
    public static void main(String[] args) {
        // ID AND DEPARTMENT INSIDE
        Scanner in = new Scanner(System.in);
        int empID = in.nextInt();
        String department = in.next();

        switch(empID){
            case 1:
                System.out.println("Sneha");
                break;
            case 2:
                System.out.println("Mamatha");
                break;
            case 3:
                switch(department){
                    case "IT":
                        System.out.println("IT Department");
                        break;
                    case "Management":
                        System.out.println("Management Department");
                        break;
                    case "Business":
                        System.out.println("Business Department");
                        break;
                    default:
                        System.out.println("Invalid");
                }
                break;      // break is mandatory and important
            default:
                System.out.println("Invalid");
        }
    }
}
