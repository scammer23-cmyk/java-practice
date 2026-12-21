package numbersProblem;

import java.util.Scanner;

public class BuzzNumber {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();

        if((num%7==0 || num%10 == 7) && num != 0){
            System.out.print("BUZZ NUMBER.");
        }else {
            System.out.print("NOT A BUZZ NUMBER.");
        }
    }
}
