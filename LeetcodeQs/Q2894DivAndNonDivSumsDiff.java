package LeetcodeQs;

public class Q2894DivAndNonDivSumsDiff{
//In this ques we have to find the req sums of nums from [1,n] which are div by and not div by m and then return their difference

public int differenceOfSums(int n, int m) {
      int num1=0;
      int num2=0;
      for(int i=1;i<=n;i++){
        if(i%m==0){
            num2=num2+i;
        }
        else{
            num1=num1+i;
        }
      } 
      return num1-num2; 
    }}