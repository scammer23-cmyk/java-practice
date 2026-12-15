package digitmanipulation;

import java.util.Scanner;

public class DigitOccurrence {
    public static void main( String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a number to find digit occurrence: ");
        int num = sc.nextInt();
        System.out.print("Enter the digit: ");
        int k=sc.nextInt();
        int freq=0;

        do{
            int digit = (int)(num%10);
            if(digit==k){
                freq++;
            }
            num /=10;
        }while(num>0);


        System.out.print("Total "+k+"'s is/are: "+freq);

        sc.close();
    }
}
