package numbersProblem;

import java.util.Scanner;

public class FibonacciNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to print Fibonacci Sequence: ");
        int n=sc.nextInt();
        int first =0;
        int second =1;
        for(int i =1; i<=n; i++){
            int next = first;
            System.out.print(next+" ");
            first = second;
            second = second + next;
        }


        sc.close();
    }
}
