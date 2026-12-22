package numbersProblem;

import java.util.Scanner;

public class CoPrime {
    //euclidean algorithm
    static int euclideanGCD(int a, int b){
        int min=Math.min(a,b);
        int max=Math.max(a,b);
        while(min != 0){
            int temp =min;
            min= max%min;
            max= temp;
        }
        return max;
    }


    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two number to check co-prime: ");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int GCD = euclideanGCD(num1, num2);
        if(GCD == 1){
            System.out.print("CO-PRIME");
        }else{
            System.out.print("NOT CO-PRIME");
        }


        sc.close();
    }
}
