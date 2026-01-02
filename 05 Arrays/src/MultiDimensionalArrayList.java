import java.util.Scanner;
import java.util.ArrayList;

public class MultiDimensionalArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // syntax of multiDimensional ArrayList
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        // intialaization
        for(int i = 0 ; i < 2 ; i++){
            list.add(new ArrayList<>());
        }

        // add elements
        for(int i = 0 ; i < 2 ; i++){
            for(int j = 0 ; j < 2 ; j++){
                list.get(i).add(sc.nextInt());
                // addng in multi AL
            }
        }
        System.out.println(list);
    }
}
