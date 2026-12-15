package digitmanipulation;

import java.util.Scanner;

public class DigitOrder {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check it is non-decreasing?: ");
        long num=sc.nextLong();
        boolean isNonDecreasing=true;
        int rightDigit = (int)(num%10);
        
        num = num/10;
        while(num>0){
            int leftDigit = (int)(num%10);

            if(leftDigit>rightDigit) {
                isNonDecreasing = false;

            }

            rightDigit = leftDigit;
            num /=10;
        }

        System.out.println(isNonDecreasing? "YES" : "NO");

        sc.close();
    }
}
