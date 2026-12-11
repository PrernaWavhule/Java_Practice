import java.util.Scanner;

class StringToArrays2{

    public static int countWord(String s){
        int count = 0;

        for(int i = 0; i < s.length(); i++){
            if(\){
                count++;
            }
        }

        return count;
    }

    public static String[] printEachWordInDifferentLine(String str){
        String t = "";
        int j = 0;
        int words = countWord(str);
        String[] ar = new String[words];

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ' '){
                t += str.charAt(i);
            }
            else if(t.length() > 0){
                
                    ar[j] = t;
                    j++;
                    t = "";
                
            }
        }
        
        if(t.length() > 0){
            ar[j] = t;
        }

        return ar;
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        String[] res = printEachWordInDifferentLine(str);

        for(int i = 0; i < res.length; i++){
            System.out.println(res[i]);
        }

        scan.close();
    }
}