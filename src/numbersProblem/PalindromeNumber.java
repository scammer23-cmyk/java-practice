package numbersProblem;

import java.util.Scanner;

public class PalindromeNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int temp=num;
        int rev=0;
        while(temp>0){
            int digit = temp%10;
            rev = rev*10 + digit;
            temp /=10;
        }

        if(num==rev){
            System.out.print("PALINDROME.");
        }else {
            System.out.print("NOT A PALINDROME.");
        }

        sc.close();

    }
}
