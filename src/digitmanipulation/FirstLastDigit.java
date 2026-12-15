package digitmanipulation;

import java.util.Scanner;

public class FirstLastDigit {
    //method for digit counter
//    static long ReverseFn(long x){
//        long res=0;
//        while(x!=0){
//            res *=10;
//            res += x%10;
//
//            x /=10;
//        }
//        return res%10;
//    }


    //2nd  method
//    static long firstDigit(long x){
//        while(x>9 ){
//            x=x/10;
//        }
//         return x;
//    }
    
    // alternate method & optimized
    static long firstDigit(long x){
        long res = 0;
        while(x != 0 ){
            x=x/10;
            if(x !=0){
                res=x;
            }
        }
         return res;
    }


    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to extract first and last digit: ");
        long n=sc.nextLong();

        System.out.println("First: "+ firstDigit(n));
//        System.out.println("First digit is: "+ ReverseFn(n));
        System.out.println("Last digit is: "+ n%10);

        sc.close();

    }
}
