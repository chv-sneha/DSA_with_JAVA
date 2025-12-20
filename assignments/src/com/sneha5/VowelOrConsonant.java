//package com.sneha5;

//public class VowelOrConsonant {
//    // Java Program Vowel Or Consonant
//    public static void main(String[] args) {
//        char ch = 'l';
//
//        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
//                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
//            System.out.println("Vowel");
//        } else {
//            System.out.println("Consonant");
//        }
//    }
//}



package com.sneha5;

public class VowelOrConsonant {
    public static void main(String[] args) {
        String str = "a";

        if (str.equals("a") || str.equals("e") || str.equals("i") ||
                str.equals("o") || str.equals("u") ||
                str.equals("A") || str.equals("E") || str.equals("I") ||
                str.equals("O") || str.equals("U")) {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
    }
}




