package numbersProblem;

import java.util.Scanner;

public class UglyNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");

        int n=sc.nextInt();

        boolean isUgly = true;
        for(int i=2; i*i<=n; i++){
            while(n%i==0){

                if(i >= 7){
                    isUgly = false;
                    break;
                }
                n /=i;
            }
        }

       if(isUgly && n<=5){
           System.out.print("Ugly Number.");
       }else{
           System.out.print("Not a ugly Number.");
       }

        sc.close();

    }
}
