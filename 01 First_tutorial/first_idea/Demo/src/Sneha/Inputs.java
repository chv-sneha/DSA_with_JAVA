package Sneha;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        System.out.println("Enter name :");
//        int roll = sc.nextInt();
//        System.out.println("Roll no:" + roll);
//        String name = sc.nextLine();
//        System.out.println("Name: " +  name);
//        System.out.println("Enter float number:");
//        float marks = sc.nextFloat();
//        System.out.println("float number:" + marks );

        // type casting in java
//        int num = (int) (89.897);
//        System.out.println(num);

        // automatic type promotion in expressions
//        int a = 257;     // assume that max siz of byte is 256
//        byte b = (byte) (a);    // type conversion from int to byte
//        System.out.println(b);   // ans = 1 because max size is 256. Hence it does 257 % 256 = 1

//        byte a = 50;
//        byte b = 40;
//        byte c = 100;
//        int res = a * b / c;
//        System.out.println(res);
        // Here while evaluating the expressions java will automatically convert them into int for
        // evaluating 50 * 40 = 2000 which easily exceeds the byte size 256 , Hence it converts into int

//        byte b = 60;
//        b = b * 2;   //error

        //automatic  type conversion
//        int num = 'A';  // 65 because ASCII value of A
//        System.out.println(num);

        byte b = 42;
        int i = 90;
        short s = 1024;
        float f = 98.98f;
        double d = 767.9756;
        double res =  ( b * i ) + ( s - f) * ( d - f);
        System.out.println(( b * i ) + " " + ( s - f) + " " + ( d - f));
        // int + float * double = double since double is highest
        System.out.println(res);

    }
}
