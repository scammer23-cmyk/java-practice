package numbersProblem;

import java.util.Scanner;

public class UniqueDigit {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= sc.nextInt();
        boolean isUnique = true;
        while(num != 0){
            int d=num%10;
            int n= num/10;
            while(n != 0){
                if(n%10==d){
                    isUnique = false;
                    break;
                }
                n /=10;
            }
            num /= 10;

        }

        if(isUnique){
            System.out.print("UNIQUE.");
        }else{
            System.out.print("NOT UNIQUE.");
        }

        sc.close();
    }
}
