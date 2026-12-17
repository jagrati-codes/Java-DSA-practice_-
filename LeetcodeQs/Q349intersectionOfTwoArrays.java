package LeetcodeQs;

import java.util.HashSet;

public class Q349intersectionOfTwoArrays {
    //The intersection of two arrays is defined as the set of elements that are present in both arrays.
    //In this question we have to return the intersection of two arrays also each element in result must be unique
    public int[] intersection(int[] nums1, int[] nums2) {
      int i=0;
      int n1=nums1.length;
      int n2=nums2.length;
      HashSet<Integer> ans=new HashSet<>();
      while(i<n1){
        for(int j=0;j<n2;j++){
        if(nums1[i]==nums2[j]){
            ans.add(nums1[i]);
        }
      }
        i++;
      }

      int [] arr=new int[ans.size()];
      int k=0;
      for (int x:ans){
        arr[k]=x;
        k++;
      }
        return arr;
    } 
}
