package digitmanipulation;

import java.util.Scanner;

public class ProductOfDigits {
    //method for digit counter
    static int ProductFn(int x){
        int prod=1;
        while(x!=0){
            prod = prod * (x%10);
            x /=10;
        }
        return prod;
    }



    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to product its all digits: ");
        int n=sc.nextInt();

        int result = ProductFn(n);
        System.out.print("Product of digits are: "+ result);

        sc.close();

    }
}
