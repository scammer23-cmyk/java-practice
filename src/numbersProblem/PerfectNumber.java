package numbersProblem;

import java.util.Scanner;

public class PerfectNumber {

    static void main() {

        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int num=sc.nextInt();

        int sum=0;
        if(num>0){
            for(int i=1; i<=num/2; i++){
                if(num%i==0){
                    sum += i;
                }
            }
        }else
            System.out.print("Invalid Input !!!");

        if(sum==num){
            System.out.print("Perfect number");
        }else{
            System.out.print("Not a perfect number");
        }

        sc.close();
    }
}
