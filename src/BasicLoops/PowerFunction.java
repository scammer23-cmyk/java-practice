package BasicLoops;
//Calculate a raised to b without Math.pow()
import java.util.Scanner;

public class PowerFunction {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter base: ");
        int base=sc.nextInt();
        System.out.print("Enter exponent: ");
        int exp=sc.nextInt();

        //non-negative convert
        int count= Math.abs(exp);

        float result=1;
        for(int i=1; i<=count; i++){
            result *=base;
        }
        if(exp<0){
            result=(1/result);
        }

        System.out.print(base+" to the power "+exp+ ": "+ result);


    }
}
