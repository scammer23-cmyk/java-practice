package digitmanipulation;

import java.util.Scanner;

public class DigitFinder {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long num=sc.nextLong();
        System.out.print("Enter the digit to find: ");
        int key=sc.nextInt();
        boolean isFound=false;
        while(num>0){
            int digit= (int)(num%10);
            if(digit==key){
                isFound=true;
                break;
            }
            num /=10;
        }

        if(isFound){
            System.out.print("Found.");
        }else
            System.out.print("Not Found !!!");

        sc.close();
    }
}
