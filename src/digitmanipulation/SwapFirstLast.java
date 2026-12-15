package digitmanipulation;

import java.util.Scanner;

public class SwapFirstLast {

    //reverse fn
    static long ReverseNumber(long x){
        long rev=0;
        do{
            long digit= x%10;
            rev = rev*10 + digit;
            x /=10;
        }while(x>0);

        return rev;
    }

    static void main() {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number to swap first and last digits: ");
        long num=sc.nextLong();

        long first=num%10;
        num /=10;
        long rev = ReverseNumber(num);
        long last= rev%10;
            rev /=10;


            long swap = first;

        while(rev != 0){
            long digit = rev % 10;
            swap = swap*10 + digit;
            rev /=10;

        }
        swap = swap*10 + last;


        System.out.println("First: "+last+" and Last: "+first);

        System.out.println("After Swapping: "+ swap);

        sc.close();

    }
}
