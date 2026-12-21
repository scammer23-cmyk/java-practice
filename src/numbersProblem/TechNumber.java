package numbersProblem;

import java.util.Scanner;

public class TechNumber {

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
        int num=sc.nextInt();
        int org=num;

        int digits= countdigit(num);
        if(digits % 2 ==0){
            digits /=2;
        }else{
            System.out.print("Odd digits: Not a tech number!!!");
        }
        int result=0;
        while(num != 0){
            result += num % ((int)Math.pow(10, digits));
            num /= (int)Math.pow(10, digits);
        }


        if(result*result == org){
            System.out.print("TECH NUMBER.");
        }else{
            System.out.print("NOT A TECH NUMBER!!!");
        }


        sc.close();

    }
}
