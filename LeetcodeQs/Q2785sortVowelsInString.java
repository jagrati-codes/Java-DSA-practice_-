package LeetcodeQs;

import java.util.Arrays;

public class Q2785sortVowelsInString {
    //In this question we have to replace the unsorted vowel order to sorted vowel order in the given string
    //  (acc. to ASCII values) by keeping the consonants at same index

     public String sortVowels(String s) {
      char [] arr= new char[s.length()];

      int i=0;
      for(char ch: s.toCharArray()){
         if(ch=='a' || ch=='A' || ch=='e' || ch=='E'|| ch=='i' || ch=='I' || ch=='o' || ch=='O'|| ch=='u' || ch=='U'){
           arr[i]=ch;
           i++;
        }}

        Arrays.sort(arr,0,i);
        int j=0;
        StringBuilder str=new StringBuilder(s);

     for(int k=0;k<str.length();k++){
        if(str.charAt(k)=='a' || str.charAt(k)=='A' || str.charAt(k)=='e' ||str.charAt(k)=='E'|| str.charAt(k)=='i' || str.charAt(k)=='I' || str.charAt(k)=='o' || str.charAt(k)=='O'|| str.charAt(k)=='u' || str.charAt(k)=='U'){
            str.setCharAt(k,arr[j]);
            j++;
        }
    }
      return str.toString();
    } 
}
