public class SearchInRange1 {
    public static void main(String[] args) {
        String str = "prabhas";
        char target = 'b';
        System.out.println(search( str, target, 1, 6 ));
    }

    static int search( String name , char target, int start, int end){
        // Both are same but different ways !
        if( name.length() == 0 ){
            return -1;
        }

//        if(name.isEmpty()){
//            return -1;
//        }

        for( int i = start ; i <= end  ; i++){
            if(name.charAt(i) == target){
                return i;
            }
        }
        return -1;

    }
}
