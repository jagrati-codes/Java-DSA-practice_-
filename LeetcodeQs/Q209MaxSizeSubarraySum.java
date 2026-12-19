package LeetcodeQs;

public class Q209MaxSizeSubarraySum {
     public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int st=0;
        int sum=0;
        int ans=Integer.MAX_VALUE;
        for(int end=0;end<n;end++){
            sum=sum+nums[end];
            while(sum>=target){
                ans=Math.min(ans,end-st+1);
                sum=sum-nums[st];
                st++;
        }
    }if(ans==Integer.MAX_VALUE){
            return 0;
        }
    return ans;
}
}
