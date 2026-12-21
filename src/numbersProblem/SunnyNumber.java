package numbersProblem;

import java.util.Scanner;

public class SunnyNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num += 1;
        int result= (int)Math.sqrt(num);
        if(result*result == num){
            System.out.print("Sunny Number.");
        }else{
            System.out.print("Not a Sunny Number.");
        }


        sc.close();

    }
}
