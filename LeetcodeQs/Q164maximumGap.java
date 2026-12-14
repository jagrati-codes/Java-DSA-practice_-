package LeetcodeQs;

import java.util.Arrays;

public class Q164maximumGap {

    //In this ques ,we have to return the maximum difference between two successive elements in given array sorted form.
    //If the array contains less than two elements, return 0

      public int maximumGap(int[] nums) {
       if(nums.length<2){
        return 0;
       } 
    Arrays.sort(nums);
       int st=0;
       int end=1;
       int maxGap=Integer.MIN_VALUE;
       while(st<end && end<nums.length){
        int difference=nums[end]-nums[st];
        maxGap=Math.max(maxGap,difference);
        st++;
        end++;
       }
       return maxGap;
    }
}
