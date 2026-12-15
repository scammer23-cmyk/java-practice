package digitmanipulation;

import java.util.Scanner;

public class SumDigits {
    //method for digit counter
    static int SumFn(int x){
        int sum=0;
        while(x!=0){
            sum = sum + (x%10);
            x /=10;
        }
        return sum;
    }



    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to sum its all digits: ");
        int n=sc.nextInt();

        int result = SumFn(n);
        System.out.print("Sum of digits are: "+ result);

        sc.close();

    }
}
