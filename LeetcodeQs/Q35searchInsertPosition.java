package LeetcodeQs;

public class Q35searchInsertPosition {
    //In this question we are given an sorted array and we have to return the index of the target element (IF FOUND) ,
    // IF NOT FOUND--return the index where it would be present in O(log n)
     public int searchInsert(int[] nums, int target) {
       int n=nums.length;
       int st=0;
       int end=n-1; 
       
       while(st<=end){
        int mid=st+(end-st)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]<target){
            st=mid+1;
        }
        else{
            end=mid-1;
        }
       }
      return st; }
}
