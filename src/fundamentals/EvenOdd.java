package fundamentals;
import java.util.Scanner;
public class EvenOdd {
    static void main() 

     {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= Math.abs(sc.nextInt());


        // using loop; time complexity O(n)
//        while(n != 1 && n != 0){
//            n= n-2;
//        }
//        if (n==0)
//            System.out.print("Even");
//        else
//            System.out.print("Odd");

        //using bitwise operation
        if((n&1) == 0){
            System.out.print("Even");
        }else
            System.out.print("Odd");

        sc.close();
    }
}
