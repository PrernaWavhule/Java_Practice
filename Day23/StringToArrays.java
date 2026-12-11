import java.util.Scanner;

class StringToArrays{


    public static void printAllSubStrings(String s){
        for(int size = 1; size <= s.length(); size++){
            for(int i = 0; i <= s.length()-size; i++){
                String t = "";
                for(int j = i; j < size+i; j++){
                    t += s.charAt(j);
                }
                System.out.println(t);
            }
        }
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        printAllSubStrings(str);
        scan.close();
    }
}