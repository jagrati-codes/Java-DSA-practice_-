package LeetcodeQs;

import java.util.ArrayList;
import java.util.List;

public class Q2161partitionArrayAccToPivot {
//In this question we have to arrange the elements by keeping elements<pivot on left, the elements==pivot in between and 
//elements>pivot on right without changing the order 

     public int[] pivotArray(int[] nums, int pivot) {
       List<Integer> l1=new ArrayList<>();
       List<Integer> l2=new ArrayList<>();
       List<Integer> l3=new ArrayList<>();

       for(int i=0;i<nums.length;i++){
        if(nums[i]<pivot){
            l1.add(nums[i]);
        }else if(nums[i]==pivot){
            l2.add(nums[i]);
        }else{
            l3.add(nums[i]);
        }
       } 
      
      for(int i=0;i<l1.size();i++){
        nums[i]=l1.get(i);
      }
      for(int j=0;j<l2.size();j++){
        nums[l1.size()+j]=l2.get(j);
      }
      for(int k=0;k<l3.size();k++){
        nums[l1.size()+l2.size()+k]=l3.get(k);
      }
      
       return nums;
    }
}