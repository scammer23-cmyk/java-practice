package BasicLoops;
//Sum even and odd numbers separately up to N.
import java.util.Scanner;

public class SumOfEvenOdd {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number(N): ");
        int num=sc.nextInt();
        int sumEven=0;
        int sumOdd=0;
        //using loop
        for(int i=1; i<=num; i++){

            if(num%i==0){
                sumEven+=i;
            }else
                sumOdd+=i;
        }
        System.out.println("Sum of all Even: "+sumEven);
        System.out.println("Sum of all Odd: "+sumOdd);
    }
}
