import java.util.Arrays;

public class SearchInStrings {
    public static void main(String[] args) {
        String name = "sneha";
        char target = 'e';
        System.out.println(linearSearch1(name, target));

        // Arrays.toString(name.toCharArray()) : [s, n, e, h, a]
        // Converts string into a character array
        System.out.println(Arrays.toString(name.toCharArray()));

    }


    // using i to iterate
    static boolean linearSearch2(String str, char target) {
        if (str.length() == 0) {
            return false;
        }

        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)) {
                return true;
            }
        }
        return false;
    }


    static boolean linearSearch1(String str, char target) {
        if(str.length() == 0){
            return false;
        }
        // str.toCharArray : Converts string into a char array
        // Iterates through each character
        for( char ch : str.toCharArray()){
            if(ch == target){
                return true;
            }
        }
        return false;
    }
}
