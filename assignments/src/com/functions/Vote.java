package com.functions;
import java.util.*;

// A person is eligible to vote if his/her age is greater than or equal to 18.
// Define a method to find out if he/she is eligible to vote.

public class Vote {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age = input.nextInt();

        if (ageVote(age)) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
    }

    public static boolean ageVote(int age) {
        return age >= 18;
    }
}

