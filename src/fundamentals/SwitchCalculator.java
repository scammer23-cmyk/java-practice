package fundamentals;

import java.util.Scanner;

public class SwitchCalculator {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int operator=1;
        while(operator != 0) {
            System.out.println("Welcome to Calculator: ");
            System.out.print("Enter first number: ");
            float num1=sc.nextFloat();

            System.out.print("Enter second number: ");
            float num2= sc.nextFloat();
            float res=0;

            System.out.println("----- Choose one of the operator ----- ");
            System.out.println("Enter (1):Addition(+): ");
            System.out.println("Enter (2):Subtraction(-): ");
            System.out.println("Enter (3):Multiplication(*): ");
            System.out.println("Enter (4):Quotient(/): ");
            System.out.println("Enter (5):Remainder(%): ");
            System.out.println("Enter (0): to exit: ");
            System.out.print("Enter: ");
             operator = sc.nextInt();

            switch (operator) {
                case 0:
                    System.out.println("Successfully Exited !!!");
                    return;
                case 1:
                    res = num1 + num2;
                    System.out.println("Result: " + res);
                    break;
                case 2:
                    res = num1 - num2;
                    System.out.println("Result: " + res);
                    break;
                case 3:
                    res = num1 * num2;
                    System.out.println("Result: " + res);
                    break;
                case 4:
                    res = num1 / num2;
                    System.out.println("Result: " + res);
                    break;
                case 5:
                    res = num1 % num2;
                    System.out.println("Result: " + res);
                    break;
                default:
                    System.out.println("Enter a valid number otherwise, enter (0) to Exit.");

            }



            System.out.println();

        }


    }
}
