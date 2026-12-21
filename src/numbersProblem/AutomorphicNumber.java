package numbersProblem;

import java.util.Scanner;

public class AutomorphicNumber {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int sq=(int)Math.pow(num, 2);
        int last = sq%100;


        if(num==last){
            System.out.print("Automorphic Number.");
        }else{
            System.out.print("Not a Automorphic Number.");
        }


        sc.close();
    }
}
