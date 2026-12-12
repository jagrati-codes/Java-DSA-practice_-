package LeetcodeQs;

public class Q75sortColors {
    //In this question 0, 1, and 2 represent the color red, white, and blue, respectively 
    //and we have to sort the array in-place
  public void sortColors(int[] nums) {
        int st=0;
        while(st<nums.length){
        for(int end=0;end<nums.length-1;end++){
            if(nums[end]>nums[end+1]){
                int temp=nums[end];
                nums[end]=nums[end+1];
                nums[end+1]=temp;
            }
            
        }st++;
    }   
}}
