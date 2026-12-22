package numbersProblem;

import java.util.Scanner;

public class SmithNumber {
    //method for digits summation
    static int sumOfDigits(int x){
        int sum=0;
        while(x!=0){
            sum = sum + (x%10);
            x /=10;
        }
        return sum;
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
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        sc.close();

        if(primeChecker(n)){
            System.out.print("Not a smith number.");
            return;
        }

        int digitSum = sumOfDigits(n);

        // prime num
        int pfSum =0;
        for(int i=2; i*i<=n; i++){
            while(n%i==0){
                pfSum += sumOfDigits(i);
                n /=i;
            }
        }
        if(n>1){
            pfSum += sumOfDigits(n);
        }

       if(digitSum == pfSum){
           System.out.print("Smith Number.");
       }else{
           System.out.print("Not a smith number.");
       }







    }





}
