package BasicLoops;
//Print all factors.
import java.util.Scanner;

public class PrintFactor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to print its all factor: ");
        int num= sc.nextInt();
        if(num==0){
            System.out.print( "zero has 0 factor!!!");
            return;
        }

        System.out.println("Factors of "+num+ " are: ");
        for(int i=1; i<=num; i++){
            if(num%i==0){
                System.out.println(i);
            }
        }


    }
}
