// largest among three numbers

package fundamentals;
import java.util.Scanner;
public class LargestNumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a>b && a>c){
            System.out.print("Largest: "+ a);
        }else if(b>a && b>c){
            System.out.print("Largest: "+ b);
        } else if (c>a && c>b)
            System.out.print("Largest: "+ c);
        else
            System.out.print("All are equal!");
        
        sc.close();
    }
}
