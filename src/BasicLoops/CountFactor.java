package BasicLoops;
//count factors
import java.util.Scanner;

public class CountFactor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to print its all factor: ");
        int num= sc.nextInt();
        if(num==0){
            System.out.print( "zero has 0 factor!!!");
            return;
        }

        int counter=0;

        for(int i=1; i<=num; i++){
            if(num%i==0){
                counter++;
            }
        }
        System.out.println("Total count of factors of "+num+ " are: "+counter);


    }
}
