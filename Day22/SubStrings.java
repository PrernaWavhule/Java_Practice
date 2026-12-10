import java.util.Scanner;

class SubStrings{

    public static String findSubString(String s1, String s2){
        int i = 0, j = 0;

        while(i < s1.length() && j < s2.length()){
            if(s1.charAt(i) == s2.charAt(j)){
                i++;
                j++;
            }
            else{
                i++;
            }
        }

        return  j == s2.length() ? "Yes" : "No";
    }

    public static void printAllSubStringInGivenSize(String s, int size){
        for(int i = 0; i <= s.length()-size; i++){
            String t = "";
            for(int j = i; j < i + size; j++){
                t += s.charAt(j);
            }
            System.out.println(t);
        }
    }

    public static int countOfSecondSubStringInFirstString(String s1, String s2){
        int count = 0;
        int size = s2.length();
        for(int i = 0; i <= s1.length()-size; i++){
            String t = "";
            for(int j = i; j < i + size; j++){
                t += s1.charAt(j);
            }
            if(t.equals(s2)){
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String s){
        int i = 0, j = s.length()-1;
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            else{
                i++;
                j--;
            }
        }
        return true;
    }

    public static void printSubStringIfItIsPalindrome(String s, int size){
        for(int i = 0; i <= s.length()-size; i++){
            String t = "";
            for(int j = i; j < i+size; j++){
                t += s.charAt(j);
            }
            if(isPalindrome(t)){
                System.out.println(t);
            }
        }
    }

    public static void longestPalindromeSubString(String s){
        for(int size = s.length()-1; size >= 1; size--){
            for(int i = 0; i <= s.length()-size; i++){
                String t = "";
                for(int j = i; j < i+size; j++){
                    t += s.charAt(j);
                }
                if(isPalindrome(t)){
                    System.out.println(t);
                    return;
                }
            }
        }
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String s1 = scan.nextLine();
        // String s2 = scan.nextLine();
        // int size = scan.nextInt();

        // System.out.println(findSubString(s1, s2));
        // printAllSubStringInGivenSize(s1, 4);
        // System.out.println(countOfSecondSubStringInFirstString(s1, s2));
        // printSubStringIfItIsPalindrome(s1, size);
        longestPalindromeSubString(s1);
        // mississippi

        // System.out.println(isPalindrome("sipp"));

        scan.close();
    }
}