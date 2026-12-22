package numbersProblem;

import java.util.Scanner;

public class AmicableNumber {
    //proper divisor sum method
    static int sumFactor(int a){
        int sum=1;
        for(int i=2; i<= a/2; i++ ){
            if(a%i ==0){
                sum +=i;
            }
        }

        return sum;
    }


    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        int factorSum1 = sumFactor(num1);
        int factorSum2 = sumFactor(num2);

        if((factorSum1 == num2) && (factorSum2 == num1)){
            System.out.print("Amicable Number.");
        }else{
            System.out.print("NOT Amicable Number.");
        }


        sc.close();
    }
}
