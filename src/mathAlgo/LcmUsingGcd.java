package mathAlgo;

import java.util.Scanner;

public class LcmUsingGcd {

    //GCD using euclidean algorithm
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

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two number to find its LCM: ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        int lcm= (a*b)/ euclideanGCD(a,b);
        System.out.print("LCM: "+lcm);

        sc.close();
    }
}


