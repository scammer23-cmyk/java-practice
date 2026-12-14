package BasicLoops;
//Calculate factorial.

import java.util.Scanner;

public class CaculateFactorial {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number find its Factorial: ");
        long num= sc.nextLong();
        if(num<0){
            System.out.print("Error: Factorial of negative number is not defined !!!");
            return;
        }


        long fact=1;
        for(int i=1; i<=num; i++){
            fact *=i;
        }
        System.out.print("Factorial of "+num+ ": "+fact);
    }
}
