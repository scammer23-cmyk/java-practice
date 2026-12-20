package mathAlgo;

import java.util.Scanner;

public class NFibonacci {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number to print N fibonacci: ");
        int n=sc.nextInt();
        int first=0;
        int last=1;

        for(int i=1; i<=n; i++){
            int next=first ;
            System.out.print(next+" ");
            first = last;
            last = first+next;
        }

        sc.close();
    }
}
