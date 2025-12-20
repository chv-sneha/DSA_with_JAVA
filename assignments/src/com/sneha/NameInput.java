package com.sneha;
import java.util.Scanner;

public class NameInput {
    public static void main(String[] args) {
        // Q : Take name as input and print a greeting message for that particular name.
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
//        System.out.println("Good morning" + " " +  name);

        System.out.println("Enter whether its morning/afternoon/night ");
        String greet = sc.nextLine();
        if( greet.equals("morning")){
            System.out.println("Good morning" + " " +  name);
        } else if( greet.equals("afternoon")){
            System.out.println("Good afternoon" + " " +  name);
        }else{
            System.out.println("Good night" + " " +  name);
        }
    }
}
