package fundamentals;

import java.util.Scanner;

public class SwitchCalculator {
    static void main() {
        Scanner sc=new Scanner(System.in);


        while(true) {

            System.out.println("Welcome to Calculator: ");
            System.out.println("----- Choose one of the operator ----- ");
            System.out.println("Enter (1):Addition(+): ");
            System.out.println("Enter (2):Subtraction(-): ");
            System.out.println("Enter (3):Multiplication(*): ");
            System.out.println("Enter (4):Quotient(/): ");
            System.out.println("Enter (5):Remainder(%): ");
            System.out.println("Enter (0): to exit: ");
            System.out.print("Enter: ");
             int operator = sc.nextInt();
             char symbol;

             //early exiting checking
             if(operator==0){
                 System.out.println("Successfully Exited !!!");
                 return;
             }
            if(operator<1 || operator>=6){
                System.out.println("Enter a valid number otherwise, enter (0) to Exit.");
                System.out.println();
                continue;
            }

            System.out.print("Enter first number: ");
            double num1=sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2=sc.nextDouble();
            double res;


            switch (operator) {

                case 1: //addition
                    res = num1 + num2;
                    symbol='+';
                    break;
                case 2: //subtraction
                    res = num1 - num2;
                    symbol='-';
                    break;
                case 3: // multiplication
                    res = num1 * num2;
                    symbol='x';
                    break;
                case 4: // division
                    // division handling by 0
                    if(num2==0){
                        System.out.println("Cannot divide by zero.");
                        continue;
                    }

                    res = num1 / num2;
                    symbol='÷';
                    break;

                case 5: // remainder

                    if(num2==0){
                        System.out.println("Cannot modulo by zero.");
                        continue;
                    }
                    res = num1 % num2;
                    symbol='%';
                    break;
                default:
                    System.out.println("Enter a valid number otherwise, enter (0) to Exit.");
                    continue;
            }


            System.out.println(num1 +" "+ symbol +" "+ num2 +" : "+ res);
            System.out.println();

        }


    }
}
