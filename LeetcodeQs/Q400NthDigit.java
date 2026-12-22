package LeetcodeQs;
public class Q400NthDigit {
//In this question we have to return the nth digit of infinite series
public int findNthDigit(int n) {
        long dig=1;
        long num=1;
        
        while(n>dig*9*num){
            n-=num*9*dig;
            num=num*10;
            dig++;
        }
        long number=num+(n-1)/dig;
        long position=(n-1)%dig;

        String s=String.valueOf(number);
        
        return s.charAt((int)position)-'0';
    
    }}