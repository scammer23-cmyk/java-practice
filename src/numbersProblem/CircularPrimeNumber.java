package numbersProblem;

import java.util.Scanner;

public class CircularPrimeNumber {
    // digit counting method
    static int countDigit(int num){
        int digitCounter=0;
        while(num != 0){
            digitCounter++;
            num /=10;
        }
        return digitCounter;
    }


    //prime checker
    static boolean primeChecker(int num){
        if(num <=1){
            return false;
        }
        for(int i=2; i<=num/2; i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }


    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        sc.close();

        //initial prime checking
        if(!primeChecker(num)){
            System.out.print("Not a circular prime number.");
            return;
        }


        int n = countDigit(num);
        System.out.println("Digits are: "+ n); // print digit to track flow

        for(int i=1; i<n; i++){

            int divisor = (int)Math.pow(10,n-1);
            int firstDigit= num / divisor;
            int remain = num % divisor;
            remain = remain *10+ firstDigit;

            System.out.println("REV: "+remain);
            if(!primeChecker(remain)){
                System.out.print("Not a Circular Prime Number");
                return;
            }

            num=remain;

        }

        System.out.print("Circular prime number.");

    }
}
