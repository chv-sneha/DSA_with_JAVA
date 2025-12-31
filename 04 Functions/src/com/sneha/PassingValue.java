package com.sneha;

// usually the name has to be changed but tit does not happen here
// because we are not changing anything we rae just creating a new object
// also strings cannot be changed
public class PassingValue {
    public static void main(String[] args) {
        String s1 = "Sneha";
        Change(s1);
        System.out.println(s1);
    }

    public static void Change(String name){
        name = "Prabhas";
    }
}
