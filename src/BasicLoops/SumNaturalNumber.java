package BasicLoops;
//Sum first N natural numbers

import java.util.Scanner;

public class SumNaturalNumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Natural number(n): ");
        int n=sc.nextInt();
        int sum=0;
//        using loop
        if(n>=1) {
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
        }else {
            System.out.print("Enter a positive number !!!");
            return;
        }


        //without loop-- using formula
//        int sum= (n*(n+1))/2;


        System.out.print("Sum: "+ sum);
    }
}
