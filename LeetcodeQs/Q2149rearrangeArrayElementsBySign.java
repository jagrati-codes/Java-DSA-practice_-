package LeetcodeQs;

public class Q2149rearrangeArrayElementsBySign {
    //In this question we have to arrange the elements alternately acc. to its sign (starting with positive) {e.g. [2,-8,6,-7,1,-3] }
    public int[] rearrangeArray(int[] nums) {
      int [] arr=new int [nums.length];
      int e=0;
      int o=1;
      
       for(int i=0;i<nums.length;i++){
        if(nums[i]>0){
            arr[e]=nums[i];
            e=e+2;
        }
        else{
            arr[o]=nums[i];
            o=o+2;
        }
       }
       return arr;
    }
}

