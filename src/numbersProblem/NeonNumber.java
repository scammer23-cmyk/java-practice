package numbersProblem;

import java.util.Scanner;

public class NeonNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:" );
        int num =sc.nextInt();

        int numCopy = (int)Math.pow(num,2);
        int digitSum=0;

        while(numCopy>0){
            digitSum += numCopy%10;
            numCopy /= 10;

        }

        if(digitSum==num){
            System.out.print("NEON NUMBER");
        }else {
            System.out.print("NOT A NEON NUMBER");
        }

        sc.close();
    }
}
