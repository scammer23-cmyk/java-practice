package mathAlgo;

import java.util.Scanner;

public class NthFibonacci {

//    static int fib(int n){
//        if(n <= 1) return n;
//
//        int prev=0;
//        int curr=1;
//
//        for(int i=2; i<n; i++){
//            int next=prev;
//            prev=curr;
//            curr= prev+next;
//        }
//        return curr;
//    }


    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number to print Nth fibonacci: ");
        int n=sc.nextInt();
        int first=0;
        int last=1;
        int next=0;
        for(int i=1; i<=n; i++){
             next=first ;
            first = last;
            last = first+next;

        }
        System.out.print(next);


//        System.out.print(fib(n));

        sc.close();
    }
}
