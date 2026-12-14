package BasicLoops;

import java.util.Scanner;

public class DivBy3and5 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to count 3 and 5 in between: ");
        int n=sc.nextInt();
        if(n<3){
            System.out.print("there are 0 three and 0 five.");
            return;
        }
        int threeCounter=0;
        int fiveCounter=0;
        int bothCounter=0;

        //using loop
        for(int i=3; i<=n; i++ ){
            if(i%3==0){
                threeCounter++;
            }
            if(i%5==0){
                fiveCounter++;
            }
            if(i%15==0){
                bothCounter++;
            }

        }

        //without loop
//        threeCounter= n/3;
//        fiveCounter= n/5;
//        bothCounter= n/15;


        System.out.println("3's : "+threeCounter);
        System.out.println("5's : "+fiveCounter);
        System.out.println("Both 3's and 5's : "+bothCounter);


    }
}
