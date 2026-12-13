package fundamentals;

import java.util.Scanner;

public class RootOfQuadratic {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a,b and c of a quadratic equation: ");
        float a=sc.nextFloat();
        float b=sc.nextFloat();
        float c=sc.nextFloat();

        //discriminant formula
        float D= (float)Math.pow(b,2) -4*a*c;

        if(D>0){
            System.out.println("Real and Distinct and D= "+D);
        }else if(D==0){
            System.out.println("Real and Equal and D= "+D);
        }else
            System.out.println("Imaginary and D= "+D);

        // finding roots
        float x= (-b - (float)Math.sqrt(D))/ (2*a);
        float y= (-b + (float)Math.sqrt(D))/ (2*a);
        System.out.println("Roots(x,y): ("+x+", " +y+ ")");

        sc.close();
    }
}
