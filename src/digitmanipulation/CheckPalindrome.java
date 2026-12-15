package digitmanipulation;

import java.util.Scanner;

public class CheckPalindrome {
    //method for digit counter
    static long PalChecker(long x){
        long res=0;
        while(x!=0){
            res *=10;
            res += x%10;

            x /=10;
        }
        return res;
    }



    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to check Palindrome: ");
        long n=sc.nextLong();

        long result = PalChecker(n);
         if(result==n){
             System.out.print("Yes: Palindrome.");
         }else
             System.out.print("Not Palindrome !!!");

        sc.close();

    }
}
