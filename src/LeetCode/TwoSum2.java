package LeetCode;

import java.util.Arrays;

public class TwoSum2 {
    static int[] twoSum(int[] nums, int target){
        int left=0;
        int right = nums.length-1;
        while(left<right){
            int sum = nums[left] + nums[right];
            if(sum == target) return new int[]{left+1, right+1};
                 else if(sum>target) right--;
                 else if(sum < target) left++;
        }

        return null;
    }

    static void main() {
        int[] arr = {1,2,4,8,16,32,64,128};
        int target =24;
        System.out.println(Arrays.toString(twoSum(arr, target)));

    }
}
