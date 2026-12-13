// second largest among three numbers

package fundamentals;
import java.util.Scanner;
public class SecondLargest {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter three number: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        //1st method
//         int sum = a+b+c;
//         int largest=1;
//         int smallest=1;
//         if(a>b && a>c){
//             largest=a;
//         }else if(b>a && b>c){
//             largest = b;
//         }else if (c>a && c>b){
//             largest =c;
//         }else{
//             System.out.print("All are equal !");
//             return;
//         }
//
//         //smallest
//        if(a<b && a<c){
//            smallest=a;
//        }else if(b<a && b<c){
//            smallest = b;
//        }else if (c<a && c<b)
//            smallest =c;
//
//        System.out.print("Second largest: "+ (sum-(largest+smallest)));

        //2nd method
        if(a==b && b==c){
            System.out.print("all are equal !!!");
        }
        else if((a>=b && a<=c) || (a>=c && a<=b)){
            System.out.print("Second largest: "+ a);
        }else if ((b>=a && b<=c) || (b>=c && b<=a)) {
            System.out.print("Second largest: "+ b);

        }else if((c>=a && c<=b) || (c>=b && c<=a)){
            System.out.print("Second largest: "+ c);
        }

        sc.close();
    }
}
