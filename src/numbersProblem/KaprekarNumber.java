package numbersProblem;

import java.util.Scanner;

public class KaprekarNumber {


    // digit counting method
    static int countdigit(int num){
        int digitCounter=0;
        while(num != 0){
            digitCounter++;
            num /=10;
        }
        return digitCounter;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();

        int digits = countdigit(num);
        int last = (num*num) % ((int)Math.pow(10, digits));
        int remaining = (num*num) / ((int)Math.pow(10, digits));

        if((remaining+last) == num){
            System.out.print("Kaprekar Number");
        }else{
            System.out.print("Not a Kaprekar Number");
        }

        sc.close();
    }
}
