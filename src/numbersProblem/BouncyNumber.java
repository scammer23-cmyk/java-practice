package numbersProblem;

import java.util.Scanner;

public class BouncyNumber {
    // digit counting method
    static int countdigit(int num){
        int digitCounter=0;
        while(num != 0){
            digitCounter++;
            num /=10;
        }
        return digitCounter;
    }

    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        sc.close();
        if(countdigit(num) <=2){
            System.out.print("Not a Bouncy Number.");
            return;
        }

        int increasingCounter=0;
        int decreasingCounter=0;

        while(num > 9){
            int digit = num%10;
            int remain = num/10;
//            System.out.println("Digit: "+digit+" Remain: "+remain);
            if(digit >= (remain%10)){
                increasingCounter++;
            } else if(digit <= (remain%10)){
                decreasingCounter++;
            }
            num /= 10;
        }

        if(increasingCounter !=0 && decreasingCounter != 0){
            System.out.print("Bouncy Number✔");

        }else
            System.out.print("Not a Bouncy Number.");


    }
}
