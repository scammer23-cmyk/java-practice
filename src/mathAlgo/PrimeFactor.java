package mathAlgo;

import java.util.Scanner;

public class PrimeFactor {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find its prime factors: ");

        int n=sc.nextInt();


       for(int i=2; i*i<=n; i++){
           while(n%i==0){
               System.out.print(i+" ");
               n /=i;
           }
       }

       if(n>1){
           System.out.print(n);
       }

sc.close();

    }
}
