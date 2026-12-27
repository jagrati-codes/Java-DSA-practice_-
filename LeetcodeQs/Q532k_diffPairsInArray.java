package LeetcodeQs;

import java.util.HashMap;

public class Q532k_diffPairsInArray {
    //In this question we have to return the number of unique pairs of array element where elements differ by k and both element must have diff indices

 public int findPairs(int[] nums, int k) {
        int c=0;
    HashMap<Integer,Integer> map=new HashMap<>();

    for(int num:nums){
        map.put(num, map.getOrDefault(num,0)+1);
    }

    if(k==0){
        for(int val:map.keySet()){
            if(map.get(val)>1){
                c++;
            }
        }
    }else{
        for(int val:map.keySet()){
            if(map.containsKey(val+k)){
                c++;
            }
        }
    }
    return c;
    }
}
