import java.util.Scanner;

class Practice{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] ar = new int[n];

        for(int i = 0; i < ar.length; i++){
            ar[i] = scan.nextInt();
        }

        printPairs(ar);
        scan.close();
    }

    public static void printPairs(int[] ar){
        for(int i = 0; i < ar.length-1; i++){
            for(int j = i + 1; j < ar.length; j++){
                if(isPrime(ar[i]) || isPrime(ar[j])){
                    System.out.println(ar[i] + " " + ar[j]);
                }
            }
        }
    }

    public static boolean isPrime(int n){
        if(n <= 1){
            return false;
        }

        for(int i = 2; i*i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }

        return true;
    }
}