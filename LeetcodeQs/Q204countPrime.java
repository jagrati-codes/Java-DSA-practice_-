package LeetcodeQs;

public class Q204countPrime {
    //In this question we are given an integer n, and required to return the number of prime numbers that are strictly less than n.
     static boolean isPrime(int num){                   //helper funtion
        if(num<2){
            return false;
        }
        else if(num==2){
            return true;
        }
        else if(num%2==0){
            return false;
        }
        else{
            for(int i=3;i*i<=num;i+=2){
                if(num%i==0){
                    return false;
                }
            }
        } return true;       
    }

    
    public int countPrimes(int n) {
       if(n<=2){
        return 0;
       }
       int count=0;
       for(int i=n-1;i>1;i--){
            if(isPrime(i)){
                count++;
            }
       }
       return count;
    }
}
