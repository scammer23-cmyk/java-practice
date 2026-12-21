package numbersProblem;

import java.util.Scanner;

public class ArmstrongNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int digitCounter=0;
        int temp=num;

        while(temp != 0){
            digitCounter++;
            temp /=10;
        }
        temp=num;

        int result=0;
        while(temp != 0){
            int digit = temp%10;
            result += (int)Math.pow(digit, digitCounter);
            temp /=10;
        }
        if(num==result){
            System.out.print("ARMSTRONG NUMBER.");
        }else {
            System.out.print("NOT A ARMSTRONG NUMBER.");
        }

        sc.close();
    }
}
