package LeetcodeQs;

public class Q162findPeakElement {
//peak element is an element that is strictly greater than its neighbors
//In this question we have to return the index of peak element in O(log n) time

 public int findPeakElement(int[] nums) {
        int st=0;
        int end=nums.length-1;
    
        if(st==0 && end==0){
            return st;
            }
        while(st<end){
            int mid=st+(end-st)/2;
            if(nums[mid]>=nums[mid+1]){
               end=mid;
                
            }else{
                st=mid+1;
                
                 }
        }
        return end;
    }

    
}