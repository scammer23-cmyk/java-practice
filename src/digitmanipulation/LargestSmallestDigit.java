package digitmanipulation;

import java.util.Scanner;

public class LargestSmallestDigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to find largest and smallest digit: ");
        int num=sc.nextInt();
        int largest=0;
        int smallest=9;
         while(num>0){
             int digit=num%10;

             if(digit>largest){
                 largest=digit;
             }
             if(digit<smallest){
                 smallest=digit;
             }
             num /=10;
         }

        System.out.println("Largest: "+largest);
        System.out.println("Smallest: "+ smallest);

        sc.close();
    }
}
