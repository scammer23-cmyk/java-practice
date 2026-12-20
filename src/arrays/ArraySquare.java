package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraySquare {
    //method to perform squaring
    static void squareArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            arr[i] = arr[i] * arr[i];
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

        squareArray(arr);
        System.out.println(Arrays.toString(arr));



        sc.close();
    }
}
