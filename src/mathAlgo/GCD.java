package mathAlgo;

import java.util.Scanner;

public class GCD {
    //brute force
    static int bruteGCD(int a, int b){
        int min= Math.min(a,b);
        int gcd=1;
        for(int i=1; i<=min; i++){
            if(a%i==0 && b%i==0){
                gcd = i;
            }
        }
        return gcd;
    }

    //reverse iteration
    static int gcd(int a, int b){
        int min= Math.min(a,b);
        int gcd =0;
        for(int i=min; i>=1; i--){
            if(a%i==0 && b%i==0){
                gcd=i;
                break;
            }
        }
        return gcd;
    }

    //euclidean algorithm
//    static int euclideanGCD(int a, int b){
//        int min=Math.min(a,b);
//        int max=Math.max(a,b);
//        while(min != 0){
//            int temp =min;
//            min= max%min;
//            max= temp;
//        }
//        return max;
//    }


    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two number to find its GCD: ");
        int a=sc.nextInt();
        int b=sc.nextInt();

//        int min=Math.min(a,b);
//        System.out.println(min);

        //brute force
        System.out.println(bruteGCD(a,b));

        // reverse iteration
        System.out.println(gcd(a,b));

        // euclidean algorithm
//        System.out.println(euclideanGCD(a,b));

        sc.close();
    }

}
