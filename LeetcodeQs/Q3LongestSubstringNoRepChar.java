package LeetcodeQs;

import java.util.HashMap;

public class Q3LongestSubstringNoRepChar {

     public int lengthOfLongestSubstring(String s) {
     int n=s.length();
     int st=0;
     int ans=0;
     HashMap<Character,Integer> freq=new HashMap<>();

     for(int end=0;end<n;end++){
        char ch=s.charAt(end);
        freq.put(ch,freq.getOrDefault(ch,0)+1);
        while(freq.get(ch)>1){
            char leftmost=s.charAt(st);
            freq.put(leftmost,freq.get(leftmost)-1);
            st++;
        }
         ans=Math.max(ans,end-st+1);
     }
     return ans;
    }
}
