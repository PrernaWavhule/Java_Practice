import java.util.Scanner;

public class StringOperations{

    public static String reverse(String s){
        String t = "";

        for(int i = s.length()-1; i >= 0; i--){
            t += s.charAt(i);
        }

        return t;
    }

    public static int countSpace(String s){
        int count = 0; 
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == ' '){
                count++;
            }
        }
        return count;
    }

    public static int countWord(String s){
        int count = 0;

        for(int i = 0; i < s.length()-1; i++){
            if(s.charAt(i) == ' ' && s.charAt(i+1) != ' '){
                count++;
            }
        }

        return s.charAt(0) == ' ' ? count : count+1;
    }


    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String s = scan.nextLine();

        // for(int i = 0; i < s.length(); i++){
        //     System.out.println(s.charAt(i));
        // }

        // System.out.println(reverse(s));
        // System.out.println(countSpace(s));
        System.out.println(countWord(s));

        scan.close();
    }
}