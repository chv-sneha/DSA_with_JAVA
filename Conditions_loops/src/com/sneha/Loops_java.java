package com.sneha;

public class Loops_java {
    public static void main(String[] args) {
        /*
                syntax of for loop

                for ( intialaization ; condition ; increement / decreement ) {
                    // body
                }
         */

        //  Q : print numbers from 1 to 10
//        for ( int num = 1 ; num <= 10 ; num++ ){
//            System.out.print( num + " ");
//        }

        // Q : print numbers from 1 to n
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        for ( int i = 1 ; i <= num ; i++){
//            System.out.print( i + " ");
//        }

        /*
              syntax of while loop

              while(condition){
                  // body
              }
         */

//        int num = 1 ;
//        while ( num <= 10 ) {
//            System.out.print( num + " " );
//            num++;
//        }


        /*
                 syntax of do-while loop

                 do{
                      //body
                  } while ( condition )
         */

        int num = 1;
        do{
            System.out.println( num + " ");
            num++;
        } while ( num <=10 );

    }
}
