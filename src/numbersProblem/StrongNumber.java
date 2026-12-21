package numbersProblem;

import java.util.Scanner;

public class StrongNumber {
    //factorial finder
    static int factorial(int n){
        if(n==1 || n==0){
            return 1;
        }
        int res=1;
        for(int i=2; i<=n; i++){
            res *=i;
        }
        return res;
    }


    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int temp = num;
        int result=0;
        while(num != 0){
            int digit=num%10;
            result += factorial(digit);
            num /= 10;
        }

        if(temp == result){
            System.out.print("Strong Number.");
        }else{
            System.out.print("NOT A STRONG NUMBER !!!");
        }

        sc.close();
    }
}
