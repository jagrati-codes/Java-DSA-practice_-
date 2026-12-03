package LeetcodeQs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Q49GroupAnagram {
     public List<List<String>> groupAnagrams(String[] strs) {
        //An anagram is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once.
        //In this question we have to group the anagram
        
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);

           if(map.containsKey(key)){
            map.get(key).add(strs[i]);
           }
           else{
            map.put(key,new ArrayList<>());
            map.get(key).add(strs[i]);
           }
        }
        return new ArrayList<>(map.values());
    }    
}
