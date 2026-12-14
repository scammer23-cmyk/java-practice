package BasicLoops;
//sum factors
import java.util.Scanner;

public class SumFactor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to sum all its factor: ");
        int num= sc.nextInt();
        if(num==0){
            System.out.print( "zero has 0 factor!!!");
            return;
        }

        int factSum=0;

        for(int i=1; i<=num; i++){
            if(num%i==0){
                factSum +=i;
            }
        }
        System.out.println("Sum of factors of "+num+ " are: "+factSum);


    }
}
