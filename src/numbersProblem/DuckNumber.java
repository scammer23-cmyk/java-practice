package numbersProblem;

import java.util.Scanner;

public class DuckNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int result=1;
        while(num>0){
            int digit= num %10;
            if(digit==0){
                result =0;
                break;
            }
            num /=10;
        }
        if(result==0){
            System.out.print("DUCK NUMBER.");
        }else {
            System.out.print("NOT A DUCK NUMBER.");
        }

        sc.close();
    }
}
