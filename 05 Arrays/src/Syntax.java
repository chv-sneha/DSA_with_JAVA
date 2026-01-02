class Syntax{
    public static void main(String[] args) {
        // Q: store a roll number
//        int roll1 = 10;
//
//        // Q: store a person's name
//        int name = "Sneha";
//
//        // Q: store 5 roll no's
        int rol1 = 1;
        int rol2 = 1;
        int rol3 = 1;
        int rol4 = 1;
        int rol5 = 1;


        // array syntax
        // To store 5 roll numbers
        int[] arr1 = {1,2,3,4,5};
        int[] arr = new int[5];
        System.out.println(arr[0]);
        // it prints 0 because intially the arr without any
        // value has a default value of 0

        String[] str = new String[5];
        System.out.println(str[0]);
        // It gives null because string array has a default literal ,
        // a special vale of null

        int[] arr2; // Declaration
        // arr2 is a reference variable being defined in stack

        arr2 = new int[5]; // Intialaization
        // object being created in the heap memory
    }
}