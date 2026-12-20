package LeetcodeQs;

public class Q58lenOfLastWord {
     public int lengthOfLastWord(String s) {
        String [] words=s.trim().split("\\s+");
        int size= words.length;
        String lstWord=words[size-1];
        
        return lstWord.length();
    }
}
