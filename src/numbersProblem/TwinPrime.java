package numbersProblem;

import java.util.Scanner;

public class TwinPrime {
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
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int num1 =sc.nextInt();
        int num2 =sc.nextInt();
        if(primeChecker(num1) && primeChecker(num2) && (Math.abs(num1-num2) == 2)){
            System.out.print("Twin Prime");
        }else{
            System.out.print("NOT Twin Prime");
        }

        sc.close();
    }
}
