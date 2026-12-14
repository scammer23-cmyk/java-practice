
// Print 1 to N without an increasing loop counter.
package BasicLoops;

import java.util.Scanner;

public class NumberPrint {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N natural number to print: ");
        int n=sc.nextInt();
        for(int i=n+1; i>1; i--){
            System.out.println(i-1);
        }
    }
}
