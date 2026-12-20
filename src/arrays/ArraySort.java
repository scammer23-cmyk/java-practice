package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraySort {
    //method
    static void sort(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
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

        sort(arr);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
