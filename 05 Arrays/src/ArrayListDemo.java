import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


public class ArrayListDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // syntax of an ArrayList
        ArrayList<Integer> list = new ArrayList<>(5);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        // output : [1, 2, 3, 4, 5]
        System.out.println(list);

        // functions of ArrayList
        System.out.println(list.get(1));

        // set update / set
        list.set(0, 99);  // it updates value 1 to 99
        System.out.println(list);  // printing the updated list

        //  to remove an item
        list.remove(3);  // item at 3 index is removed
        System.out.println(list);

        // taking an input in Arraylist
        for(int i = 0 ; i < 5 ; i++){
            list.add(input.nextInt());
        }

        // to print output / to get output
        for( int i=0 ; i < 5 ; i++){
            System.out.println(list.get(i));
            // we have to use get(index) only -> list(index) does not work here
        }
        System.out.println(list);

    }
}
