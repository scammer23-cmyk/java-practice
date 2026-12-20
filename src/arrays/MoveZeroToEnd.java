package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZeroToEnd {

    //total swaps counter
    static int swaps=0;

    static void moveZeroes(int[] arr){
        int j=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i] !=0 ){
                if(i != j){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j]= temp;
                    swaps++;
                }
                j++;
            }

        }
    }



    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter "+n+" elements in arrays: ");
        for(int i=0; i<n; i++){
            arr[i] =sc.nextInt();
        }

        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println("Total swaps: "+ swaps);


        sc.close();
    }
}
