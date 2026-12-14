package fundamentals;

import java.util.Scanner;

public class DaysInMonth {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter month(1-12): ");
        int mon=sc.nextInt();

        //month outOfBound handling
        if(mon<1 || mon>12){
            System.out.print("Error: Enter a valid month !!!");
            return;
        }
        System.out.print("Enter year(YYYY): ");
        int year=sc.nextInt();

        //Error handling for invalid year
        if(year<1){
            System.out.print("Error: Enter a valid year !!!");
            return;
        }

        //checking leap year
        boolean isLeap= (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        int days=0;
        String monthName = "";


        switch (mon){
            case 1: // january
                monthName="January";
                days=31;
                break;

            case 2: // february
                monthName="February";
                //checking leap condition
                if(isLeap){
                    days=29;
                    break;
                }
                days=28;
                break;
            case 3: //march
                monthName="March";
                days=31;
                break;
            case 4:
                monthName="April";
                days=30;
                break;
            case 5:
                monthName="May";
                days =31;
                break;
            case 6:
                monthName="June";
                days=30;
                break;
            case 7:
                monthName="July";
                days=31;
                break;
            case 8:
                monthName="August";
                days=31;
                break;
            case 9:
                monthName="September";
                days=30;
                break;
            case 10:
                monthName="October";
                days=31;
                break;
            case 11:
                monthName="November";
                days=30;
                break;
            case 12:
                monthName="December";
                days=31;
                break;
        }

        System.out.println(monthName +" "+ year+ " has "+ days+" days.");

    }
}
