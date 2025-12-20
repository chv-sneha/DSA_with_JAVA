package com.sneha1;
import java.util.Scanner;

public class AreaOfParallelogram {
    public static void main(String[] args) {
        // Q : Area Of Parallelogram
        Scanner sc = new Scanner(System.in);
        double base = sc.nextDouble();
        double height = sc.nextDouble();
        /*
            area of paralllelogram : base * height
            base : length of parallelogram
            height : perpendicular height
         */

        double area = ( base * height ) ;
        System.out.println(area);


//        AreaOfRectangle.main(new String[0]);

    }
}
