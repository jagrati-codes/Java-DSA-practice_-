package LeetcodeQs;

public class Q744findSmallestLetterGreaterThanTarget {
    public char nextGreatestLetter(char[] letters, char target) {
      int st=0;
      int end=letters.length-1;
      int ans=0;
      while(st<=end){
        int mid=st+(end-st)/2;
        if(letters[mid]<=target){
            st++;
        }
        else if(letters[mid]>target){
            ans=mid;
            end--;
        }
      }
      return letters[ans];
    }
}
