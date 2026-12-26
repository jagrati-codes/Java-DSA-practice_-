package LeetcodeQs;

import java.util.HashMap;

public class Q523continuousSubarraySum {
    //In this question we have to check whether any continuous subarray's (of min length =2) elements sum is multiple of given integer k
     public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Long,Integer> map=new HashMap<>();
        map.put(0L,-1);

        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            long remainder=(k==0)?sum: sum%k;
            if(map.containsKey(remainder)){
                if(i-map.get(remainder)>=2){
                    return true;
                }
            }else{
                map.put(remainder,i);
            }
        }
      return false;
    }
}
