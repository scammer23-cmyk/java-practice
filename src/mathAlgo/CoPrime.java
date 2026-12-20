package mathAlgo;

import java.util.Scanner;

public class CoPrime {

    //euclidean algorithm
    static int eucGCD(int a, int b){
        int min=Math.min(a,b);
        int max=Math.max(a,b);
        while(min != 0){
            int temp =min;
            min= max%min;
            max= temp;
        }
        return max;
    }


    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers to check whether it is co-prime or not: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int edgeCase= Math.min(a,b);

        int gcd = eucGCD(a,b);
        if(gcd==1 || edgeCase==1 || edgeCase == -1){
            System.out.print("Co-Prime");
        }else{
            System.out.print("Not Co-Prime");
        }

        sc.close();

    }
}
