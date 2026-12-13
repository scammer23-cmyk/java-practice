package fundamentals;
import java.util.Scanner;

public class LeapYearChecker {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a year(YYYY) to check leap: ");
        int year=sc.nextInt();
        if( (year %4 ==0 && year%100 != 0) || (year%400==0)){

                System.out.print("Leap Year");

        }else
            System.out.print("Not a Leap Year");

        sc.close();
    }
}
