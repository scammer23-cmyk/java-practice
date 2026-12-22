package numbersProblem;

import java.util.Scanner;

public class nArmstrong {
    // digit counter
    static int digitCounter(int temp) {
        int digit =0;
        while (temp != 0) {
            digit++;
            temp /= 10;
        }
        return digit;
    }

static int armstrong(int temp) {
    int result = 0;
    int power = digitCounter(temp);

    while (temp != 0) {
        int digit = temp % 10;
        result += (int) Math.pow(digit, power);
        temp /= 10;
    }
    return  result;
}

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a range(a,n): ");
        int a=sc.nextInt();
        int n=sc.nextInt();
        boolean isNotFound = true;
        for(int i=a; i<=n; i++){
            int arm = armstrong(i);
            if(i==arm){
                System.out.print(i+" ");
                isNotFound=false;
            }
        }
        if(isNotFound){
            System.out.print("No Armstrong Found !!!");
        }


        sc.close();
    }
}
