package mathAlgo;

import java.util.Scanner;

public class NGCD {

    //euclidean algorithm
    static int eucGCD(int a, int b){
        int min=Math.min(a,b);
        int max=Math.max(a,b);
        while(min != 0){
            int temp =min;
            min= max%min;
            max= temp;
        }
        return Math.abs(max);
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cases: ");
        int t= sc.nextInt();
        if(t>=2){
            System.out.print("Enter first number: ");
            int a=sc.nextInt();
            int i=1;
            int gcd=1;
            while(i != t){
                System.out.print("Enter "+(i+1)+ " n: ");
                int b= sc.nextInt();
                 gcd=eucGCD(a,b);
                a=gcd;

                i++;
            }
            System.out.print("GCD: "+ gcd);
        }
    }
}
