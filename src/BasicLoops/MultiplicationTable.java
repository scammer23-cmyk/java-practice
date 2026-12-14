package BasicLoops;

// Print multiplication table.
import java.util.Scanner;

public class MultiplicationTable {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to print its multiplication table: ");
        int num= sc.nextInt();
        if(num==0){
            System.out.print("Error: Cannot multiply zero(0) !!!");
            return;
        }
        for(int i=1; i<=10; i++){
            System.out.println(num+ " x "+ i +" = "+ num*i);
        }
    }
}
