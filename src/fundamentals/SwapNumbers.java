package fundamentals;

import java.util.Scanner;
public class SwapNumbers {
    static void main() {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a=sc.nextInt();
        System.out.print("Enter second number: ");
        int b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.print("First: "+a+ "\nSecond: "+b);

        sc.close();
    }
}
