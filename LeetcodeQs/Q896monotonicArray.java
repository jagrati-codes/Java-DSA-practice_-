package LeetcodeQs;

public class Q896monotonicArray {
    //In this question we have to check whether the given array is monotonically inc. or dec. or not
    public boolean isMonotonic(int[] nums) {
        if(nums.length==1){
            return true;
        }

     if(nums[0]<=nums[nums.length-1]){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                return false;
            }
        }
     }
     else if(nums[0]>nums[nums.length-1]){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                return false;
            }
        }
     }
     return true;   
    }
}
