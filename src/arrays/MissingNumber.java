package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MissingNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);

         System.out.print("Enter size of array: ");
         int n=sc.nextInt();
         int[] arr= new int[n];

         // elements must be between 0 to N (N=size of array)
         System.out.print("Enter "+n+" elements: ");
         for(int i =0; i<n; i++){
             arr[i] =sc.nextInt();
         }

//        first method
         int sum=0;
         for(int val:arr){
             sum+=val;
         }
         int mis = (n*(n+1))/2 - sum;
         System.out.println("Missing number: "+ mis);


         //second method
//        int mis=n;
//        Arrays.sort(arr);
//         for(int i=0; i<n; i++){
//             if((arr[i] ^ i) != 0){
//                 mis = i;
//                 break;
//             }
//         }
//        System.out.println("Missing number: "+ mis);

         // third method
//        int mis=n;
//        boolean[] seen = new boolean[n+1];
//        for(int i=0; i<n; i++){
//            seen[arr[i]] = true;
//        }
//        for(int i=0; i<n; i++){
//            if(seen[i] != true){
//                mis =i;
//                break;
//            }
//        }
//
//        System.out.println("Missing number: "+ mis);



         sc.close();
    }
}
