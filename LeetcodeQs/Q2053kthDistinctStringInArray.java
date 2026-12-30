package LeetcodeQs;

import java.util.HashMap;

public class Q2053kthDistinctStringInArray {
    //In this question we have to return the kth distinct string in the array
    //if kth disticnt does not exist then return the empty string 
     public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String st : arr) {
            map.put(st, map.getOrDefault(st, 0) + 1);
        }
        
        for (String s:arr) {
                if( map.get(s) == 1) {
                    k--;
                    if(k==0){
                        return s;
                    }
                }}
        
        return "";
    }
}
