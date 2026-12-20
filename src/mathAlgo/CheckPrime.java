package mathAlgo;

import java.util.Scanner;

public class CheckPrime {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check prime: ");
        int num=sc.nextInt();
        boolean isPrime = true;
        if (num <= 1 && num >= -1) {
            System.out.println("Not Prime");
            return;
        }

        for(int i=2; i<=num/2; i++){
            if(num%i==0){
                isPrime=false;
                break;
            }
        }

        if(isPrime){
            System.out.println("Prime");
        }else
            System.out.println("Not Prime");

        sc.close();

    }
}
