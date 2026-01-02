import java.util.*;
import java.util.Arrays;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // array of primitives
        int arr[] = new int[5];
        arr[0] = 11;
        arr[1] = 12;
        arr[2] = 13;
        arr[3] = 14;
        arr[4] = 16;
//        // internally : [11,12,13,14,16]
        System.out.println(arr[3]);

        // input using loops
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }

        // 01 : to print an array
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

        // 02 : enhanced loop to print an array
        for(int j : arr){
            System.out.print(j + " ");
        }

        // array of objects
        String str[] = new String[5];
        for(int i = 0 ; i < str.length ; i++){
            str[i] = sc.next();
        }

        System.out.println(Arrays.toString(str));
        // output : [ a, b, c, d, e]

        // modify
        str[1] = "sneha";
        System.out.println(Arrays.toString(str));

        System.out.println(str[6]); // array out of bound index error
    }
}
