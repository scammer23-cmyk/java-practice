package LeetCode;

import java.util.Arrays;

public class TwoSum {
    static int[] twoSum(int[] nums, int target){

        for(int i=0; i<nums.length-1; i++){
            for(int j=i+1; j<nums.length; j++){

                if( nums[i]+nums[j] == target ){
                    return new int[] {i,j};
                }

            }
        }
        return new int[] {};
    }
    static void main() {
        int[] a={3,2,4};
        int target = 6;
        System.out.print(Arrays.toString(twoSum(a, target)));
    }
}
