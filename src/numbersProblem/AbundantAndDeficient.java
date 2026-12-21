package numbersProblem;

import java.util.Scanner;

public class AbundantAndDeficient {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num= Math.abs(num);
        int factorSum=0;
        for(int i =1; i<=num/2; i++) {
            if (num % i == 0) {
                factorSum += i;
            }
        }

        if(factorSum>num){
            System.out.print("ABUNDANT.");
        }else if(factorSum<num){
            System.out.print("Deficient.");
        }else{
            System.out.print("Perfect.");
        }

        sc.close();
    }
}
