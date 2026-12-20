package mathAlgo;

import java.util.Scanner;

public class NthPrime {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter nth number: ");
        int n= sc.nextInt();

        int R=Integer.MAX_VALUE;

    int counter=0;

    if(n>0) {
        for (int i = 2; i <= R; i++) {

            if (i <= 1 && i >= -1)
                continue;

            boolean isPrime = true;

            for (int j = 2; j <= i / 2; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                counter++;
            }
            if (counter == n) {
                System.out.print(i + " ");
                return;
            }
        }
    }else {
        System.out.print("Enter a valid number !!!");

    }
        sc.close();

    }
}
