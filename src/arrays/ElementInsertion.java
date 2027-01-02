package arrays;

import java.util.Arrays;

public class ElementInsertion {
    static void insertIntoArray(int[] nums, int n){

    }
    static void main() {
    int[] nums= {10,20,30,40,50,0};
    int k =35;
    int index=0;

    for(int i=0; i<nums.length-2; i++){


        if(nums[i] <= k && nums[i+1] >= k ){
            index = i+1;
        }
    }
        System.out.println(index);

    for(int i = nums.length-1; i>index; i--){
        nums[i] = nums[i-1];
    }
    nums[index]= k;
        System.out.println(Arrays.toString(nums));

    int key = 35;

    }
}
