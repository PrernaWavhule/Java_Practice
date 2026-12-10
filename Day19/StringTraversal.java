import java.util.Scanner;

class StringTraversal{

    public static int countVowels(String str){
        int count = 0;
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count;
    }

    public static int countConsonants(String str){
        int count = 0;
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if((ch >= 'A' && ch <= 'Z') ||(ch >= 'a' && ch <= 'z')){
                if(!(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')){
                    count++;
                }
            }
        }
        return count;
    }

    public static void countEachSeperatly(String str){
        int vc = 0, cc = 0, nc = 0, spc = 0;
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')){
                if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    vc++;
                }
                else{
                    cc++;
                }
            }
            else if(ch >= '0' &&  ch <= '9'){
                nc++;
            }
            else{
                spc++;
            }
        }
        System.out.println("vc = " + vc);
        System.out.println("cc = " + cc);
        System.out.println("nc = " + nc);
        System.out.println("spc = " + spc);
    }

    public static String removeSpecialChar(String str){
        String t = "";
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')){
                t += ch;
            }
        }
        return t;
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        // System.out.println(countVowels(str));
        // System.out.println(countConsonants(str));
        // countEachSeperatly(str);
        // System.out.println(removeSpecialChar(str));

        scan.close();
    }
}