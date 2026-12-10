import java.util.Scanner;

class StringManipulation{

    public static String lovercaseToUppercase(String str){
        String t = "";

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                t += (char)(ch - 32);
            }
            else{
                t += ch;
            }
        }

        return t;
    }

    public static String uppercaseToLowercase(String str){
        String t = "";

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                t += (char)(ch + 32);
            }
            else{
                t += ch;
            }
        }

        return t;
    }

    public static String swapCase(String str){
        String t = "";
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                t += (char)(ch + 32);
            }
            else if(ch >= 'a' && ch <= 'z'){
                t += (char)(ch - 32);
            }
            else{
                t += ch;
            }
        }

        return t;
    }

    public static String removeSpacesStartingandEnding(String str){
        String t = "";
        int si = 0, ei = 0;

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ' '){
                si = i;
                break;
            }
        }

        for(int i = str.length()-1; i >= 0; i--){
            if(str.charAt(i) != ' '){
                ei = i;
                break;
            }
        }

        for(int i = si; i <= ei; i++){
            t += str.charAt(i);
        }

        return t;
    }

    public static String removeExtraSpaces(String str){
        String t = "";
        int si = 0, ei = 0;

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ' '){
                si = i;
                break;
            }
        }

        for(int i = str.length()-1; i >= 0; i--){
            if(str.charAt(i) != ' '){
                ei = i;
                break;
            }
        }

        for(int i = si; i <= ei; i++){
            if(str.charAt(i) != ' ' || (str.charAt(i) == ' ' && str.charAt(i+1) != ' ')){
                t += str.charAt(i);
            }
        }

        return t;
    }


    public static String printStarBefore_a(String str){
        String t = "";

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == 'a'){
                t += "*" + str.charAt(i);
            }
            else{
                t += str.charAt(i);
            }
        }

        return t;
    }

    public static int findIndexOfChar(String str, char k){
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == k){
                return i;
            }
        }
        return -1;
    }

    public static String mergeStringAndNumWithAddition(String s){
        String t = "";
        int n = 0;

        for(int i = 0; i < s.length(); i++){
            if((s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') || (s.charAt(i) >= 'a' && s.charAt(i) <= 'z')){
                t += s.charAt(i);
            }
            else if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                n += s.charAt(i) - 48;
            }
        }

        return t+n;
    }


    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        // System.out.println(lovercaseToUppercase(str));
        // System.out.println(uppercaseToLowercase(str));
        // System.out.println(swapCase(str));
        // System.out.println(removeSpacesStartingandEnding(str));
        // System.out.println(removeExtraSpaces(str));
        // System.out.println(printStarBefore_a(str));
        // System.out.println(findIndexOfChar(str, 's'));
        System.out.println(mergeStringAndNumWithAddition(str));

        scan.close();
    }
}