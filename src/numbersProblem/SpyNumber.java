package numbersProblem;

import java.util.Scanner;

public class SpyNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check SPY: ");
        int num = sc.nextInt();
        int digitSum=0;
        int digitProduct=1;
        int digit=0;
        while(num>0){
            digit = num%10;
            digitSum += digit;
            digitProduct *= digit;

            num /= 10;
        }

        if(digitSum == digitProduct){
            System.out.print("SPY NUMBER.");
        }else{
            System.out.print("NOT A SPY NUMBER !!!");
        }

        sc.close();
    }
}
