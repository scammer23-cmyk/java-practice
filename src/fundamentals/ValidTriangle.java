package fundamentals;

import java.util.Scanner;

public class ValidTriangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter three sides of a triangle: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a==0 || b==0 || c==0){
            System.out.print("Invalid Triangle !!!");
        }else if ((a+b >c) && (b+c >a) && (a+c >b)){
            System.out.print("Valid Triangle.");
        }else
            System.out.print("Invalid Triangle !!!");

        sc.close();
    }
}
