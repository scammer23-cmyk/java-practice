package numbersProblem;

import java.util.Scanner;

public class PronicNumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        boolean isPronic=false;
        int range= (int)Math.sqrt(num);
        for(int i=1; i<=range; i++){
            if(i*(i+1)==num){
                isPronic=true;
                break;
            }
        }

        if (isPronic){
            System.out.print("PRONIC.");
        }else{
            System.out.print("NOT A PRONIC");
        }

        sc.close();
    }
}
