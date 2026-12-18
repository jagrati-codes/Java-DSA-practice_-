package LeetcodeQs;

import java.util.HashSet;

public class Q202happyNumber {
// In this question we have to check if a number is happy
// replace the number by the sum of the squares of its digits. Repeat the process until the number equals 1 if this gives 1 in the end it is HAPPY

    public boolean isHappy(int n) {
       HashSet<Integer> set=new HashSet<>();

       while(n!=1 && !set.contains(n)) {
        set.add(n);
        int sum=0; 
        while(n>0){
            int dig=n%10;
            sum=sum+dig*dig;
            n=n/10;}
            
            n=sum;}

            return n==1;
         
    }
}
