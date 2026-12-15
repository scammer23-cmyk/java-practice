package digitmanipulation;

import java.util.Scanner;

public class ReverseInteger {
    //method for digit counter
    static long ReverseFn(long x){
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
        System.out.print("Enter a number reverse: ");
        long n=sc.nextLong();

        long result = ReverseFn(n);
        System.out.print("Reverse of "+n+" : "+ result);

        sc.close();

    }
}
