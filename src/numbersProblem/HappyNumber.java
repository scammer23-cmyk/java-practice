package numbersProblem;

import java.util.Scanner;

public class HappyNumber {

    //sum of squares of digit of a number
    static int sumOfSquaresOfDigit(int num){
        int sum =0;
        while(num != 0){
            int digit = num%10;
            sum += digit*digit;
            num /= 10;
        }

        return sum;
    }


    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();


        if(num<=0){
            System.out.print("NOT A HAPPY NUMBER.");
        }

        //method 2
//        int oneX=num;
//        int twoX=num;
//        do{
//            oneX =sumOfSquaresOfDigit(oneX);
//            twoX = sumOfSquaresOfDigit(sumOfSquaresOfDigit(twoX));
//
//            System.out.println("oneX: "+oneX+" twoX: "+twoX);
//        }while(oneX != twoX);
//
//
//        if(oneX==1){
//            System.out.print("HAPPY NUMBER.");
//        }else{
//            System.out.print("NOT A HAPPY NUMBER.");
//        }




        while(num != 1 && num != 4){
            int sq= sumOfSquaresOfDigit(num);
            num=sq;

        }

        if(num == 1){
            System.out.print("HAPPY NUMBER");
        }else {
            System.out.print("NOT A HAPPY NUMBER.");
        }


        sc.close();
    }
}
