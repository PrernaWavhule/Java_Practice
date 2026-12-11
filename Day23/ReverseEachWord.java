import java.util.Scanner;

class ReverseEachWord{

    public static String reverse(String str){
        String t = "";

        for(int i = str.length()-1; i >= 0; i--){
            t += str.charAt(i);
        }

        return t;
    }

    public static int wordCount(String str){
        int count = 0;

        for(int i = 0; i < str.length()-1; i++){
            if(str.charAt(i) == ' ' && str.charAt(i+1) != ' '){
                count++;
            }
        }

        return str.charAt(0) == ' ' ? count : count+1;
    }

    public static String[] inputWords(String str){
        String t = "";
        int j = 0;
        String[] ar = new String[wordCount(str)];

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ' '){
                t += str.charAt(i);
            }
            else if(t.length() > 0){
                ar[j++] = t;
                t = "";
            }
        }

        if(t.length() > 0){
            ar[j++] = t;
        }

        return ar;
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        String[] res = inputWords(str);

        for(int i = 0; i < res.length; i++){
            System.out.print(res[i] + " ");
        }
        System.out.println();

        for(int i = 0; i < res.length; i++){
            System.out.print(reverse(res[i]) + " ");
        }
        System.out.println();

        for(int i = res.length-1; i >= 0; i--){
            System.out.print(res[i] + " ");
        }
        System.out.println();

        for(int i = res.length-1; i >= 0; i--){
            System.out.print(reverse(res[i]) + " ");
        }
        System.out.println();

        for(int i = 1; i < res.length; i= i+2){
            System.out.print(res[i] + " " + res[i-1] + " ");
        }
        if(res.length % 2 != 0){
            System.out.println(res[res.length-1]);
        }

        for(int i = 0; i < res.length; i++){
            System.out.print(res[i] + res[i].length() + " ");
        }
        System.out.println();

        for(int i = 0, j = res.length-1; i < j; i++, j--){
            System.out.print(res[i] + res[j] + " ");
        }
         if(res.length % 2 != 0){
            System.out.println(res[res.length/2]);
        }

        for(int i = 0, j = res.length-1; i < j; i++, j--){
            System.out.print(reverse(res[i] + res[j]) + " ");
        }

        if(res.length % 2 != 0){
            System.out.println(res[res.length/2]);
        }

        scan.close();
    }
}