package Greedy;
import java.util.*;

class Solution {
    public int MaxAscSubArrSUM(int[] nums) {
        int maxSum=nums[0];
        int currentSum=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                currentSum+=nums[i];
            }else{
                currentSum=nums[i];
            }
            maxSum=Math.max(maxSum,currentSum);
        }
        return maxSum;
    }
}
