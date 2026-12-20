package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotation {

    //reversing function
    static void reverseArray(int[] arr, int st, int end){
        while(st<end){
            int temp = arr[st];
            arr[st]= arr[end];
            arr[end]=temp;
            st++;
            end--;
        }
    }


    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];

        if(n==0){
            System.out.print("error: 0 size !!!");
            sc.close();
            return;
        }

        System.out.print("Enter "+n+ " elements in array: ");
        for(int i =0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        System.out.print("Enter number of rotation: ");
        int k=sc.nextInt();
        k = k%n;


        //reverse first k elements
        reverseArray(arr, 0, k-1);
        //reverse remaining elements
        reverseArray(arr, k, n-1);
        // reverse all elements
        reverseArray(arr, 0, n-1);

        System.out.println(Arrays.toString(arr));

        sc.close();

    }
}
