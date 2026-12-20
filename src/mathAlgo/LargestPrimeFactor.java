package mathAlgo;

import java.util.Scanner;

public class LargestPrimeFactor {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find its largest prime factors: ");

        int n=sc.nextInt();
        int largest=0;

        for(int i=2; i*i<=n; i++){
            while(n%i==0){
//                System.out.print(i+" ");
                largest = i;
                n /=i;
            }
        }

        if(n>largest)
            largest=n;

        System.out.print("Largest prime factor: "+ largest);
        sc.close();
    }
}
