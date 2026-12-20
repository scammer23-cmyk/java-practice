package mathAlgo;

import java.util.Scanner;

public class PrintPrimeRange {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range (L,R): ");
        System.out.print("Enter staring range: ");
        int L=sc.nextInt();
        System.out.print("Enter ending range: ");
        int R=sc.nextInt();


        for(int i = L; i<=R; i++){

            if(i<=1 && i >= -1)
                continue;
            boolean isPrime=true;

            for(int j=2; j<=i/2; j++){

                if (i%j==0){
                    isPrime=false;
                    break;
                }

            }
            if(isPrime){
                System.out.print(i+ " ");
            }



        }

        sc.close();

    }
}
