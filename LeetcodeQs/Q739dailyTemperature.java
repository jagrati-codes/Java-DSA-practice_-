package LeetcodeQs;
import java.util.Stack;
public class Q739dailyTemperature {
    
     public int[] dailyTemperatures(int[] temperatures) {
       int [] ans=new int [temperatures.length];
       Stack<Integer> st=new Stack<>();
       
       for(int i=0;i<temperatures.length;i++){
        while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
            int prev=st.pop();
            ans[prev]=i-prev;
        }
        st.push(i);
       }
      return ans;
    }
}
