package numbersProblem;

import java.util.Scanner;

public class TwistedPrime {

    //reverse function
    static int reverseNum(int temp) {
        int rev=0;
        while (temp != 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp /= 10;
        }
        return rev;
    }

    //prime checker
    static boolean primeChecker(int num){
        boolean isPrime=true;
        for(int i=2; i<=num/2; i++){
            if(num%i==0){
                isPrime=false;
                break;
            }
        }
        return isPrime;
    }


    static void main() {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to check twisted prime: ");
        int num=sc.nextInt();

        boolean isNumPrime = primeChecker(num);
        boolean isRevNumPrime = primeChecker(reverseNum(num));

        if(isNumPrime && isRevNumPrime){
            System.out.print("Twisted Prime.");
        }else {
            System.out.print("Not Twisted Prime.");
        }

        sc.close();
    }
}
