package numbersProblem;

import java.util.Scanner;

public class MagicNumber {

    static int sumDigits(int n){
        int sum=0;
        while(n>0){
            sum += n%10;
            n /= 10;
        }
        return sum;
    }


    static void main() {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        
        while(num>9){
            num = sumDigits(num);
        }

        if(num == 1){
            System.out.print("MAGIC NUMBER.");
        }else{
            System.out.print("NOT A MAGIC NUMBER !!!");
        }

        sc.close();
    }
}
