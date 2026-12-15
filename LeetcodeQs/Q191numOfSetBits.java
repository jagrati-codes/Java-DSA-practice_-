package LeetcodeQs;

public class Q191numOfSetBits {
    //In this question we have to return the number of set bits
    //logic==each odd number ends with 1 
     public int hammingWeight(int n) {
        int count=0;
        while(n!=0){
        if(n%2!=0){
            count++;}
           n= n>>1;
        }
        return count;
    }
}
