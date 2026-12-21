package numbersProblem;

import java.util.Scanner;

public class HarshadNumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num;
        int digitSum=0;
        while(temp >0){
            digitSum = digitSum + (temp%10);
            temp /= 10;
        }
        if(num % digitSum == 0){
            System.out.print("Harshad Number.");
        }else{
            System.out.print("Not a Harshad Number !!!");
        }

        sc.close();
    }
}
