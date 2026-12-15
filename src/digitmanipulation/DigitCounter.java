package digitmanipulation;

import java.util.Scanner;

public class DigitCounter {
    //method for digit counter
    static int Counter(int x){
        int count=0;
        while(x!=0){
            count++;
            x = x/10;
        }
        return count;
    }



    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to count its digits: ");
        int n=sc.nextInt();

        int result = Counter(n);
        System.out.print("Total digits are: "+ result);

        sc.close();

    }
}
