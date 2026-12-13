package fundamentals;

import java.util.Scanner;

public class ElectricityBill {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Electricity Units to calculate bill: ");
        float unit=sc.nextFloat();
        float first=0;
        float second=0;
        float third=0;
        float fourth=0;
        float dummyUnit=unit;

        if(unit>=0){
            if(unit>300){
                first = unit-300;
                unit = unit-first;

                first = first*6;

            }
            if(unit>200){
                second=unit-200;
                unit=unit-second;
                second = second*4;

            }
            if(unit>100) {
                third = unit - 100;
                unit = unit - third;
                third = third * 5 / 2;
            }
            if(unit<=100) {
                fourth = unit * 3 / 2;
            }


        }else {
            System.out.print("Invalid Unit.");
            return;
        }


        float total = (first + second + third + fourth);
        float surcharge= total *20/100;
        float grandTotal = total + surcharge;
        System.out.println("Total Units: "+ dummyUnit);
        System.out.println("Electricity Charges: "+ total);
        System.out.println("Surcharge: "+ surcharge);
        System.out.println("Total Electricity Bill: "+ grandTotal);


        sc.close();
    }
}
