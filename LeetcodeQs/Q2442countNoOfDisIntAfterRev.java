package LeetcodeQs;

import java.util.HashSet;
import java.util.Set;

public class Q2442countNoOfDisIntAfterRev {
    //In this question we have to return the number of distinct integer in an array when the reverse of each element is added to it
    
      static int reverse(int n){
        int rev=0;
        int rem=0;
        while(n!=0){
            rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
        return rev;
    }
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> set =new HashSet<>();
        for(int i=0;i<nums.length;i++){
                set.add(nums[i]);
                set.add(reverse(nums[i]));
            }
        
        return set.size();
    }
}
