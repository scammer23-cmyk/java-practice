package numbersProblem;

import java.util.Scanner;

public class DisariumNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int temp = num;

        //digit counter
        int digitCounter=0;
        while(temp != 0){
            digitCounter++;
            temp /=10;
        }

        temp=num;
        int sum=0;

        while(temp != 0){
            int digit = temp%10;
            sum += (int)Math.pow(digit, digitCounter);
            digitCounter--;
            temp /= 10;
        }

        if(sum==num){
            System.out.print("Disarium Number");
        }else
            System.out.print("Not a Disarium Number");


        sc.close();

    }
}
