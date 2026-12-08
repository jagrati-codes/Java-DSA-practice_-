package LeetcodeQs;

import java.util.ArrayList;
import java.util.List;

public class Q78subsets {
    //In this question we are given an integer array nums of unique elements, and we have to return all possible subsets (the power set) in any order
//The solution set must not contain duplicate subsets
 
      public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        int m=1<<n; //2 ki pow n =total number of subsets
        List<List<Integer>> ans= new ArrayList<>();
        for(int i=0;i<m;i++){
            List<Integer> lst=new ArrayList<>();
          for(int j=0;j<n;j++){
            if((i>>j)%2==1){
                lst.add(nums[j]);
            }}
        ans.add(lst);
        }return ans;
    }
}
