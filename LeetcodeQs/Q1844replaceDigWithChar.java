package LeetcodeQs;

public class Q1844replaceDigWithChar {
     //In this ques we are given a String containing digits on the odd places and we have to replace them with char on (previous char + digit)
     
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=0;i<str.length();i++){
            if(i%2!=0){
                str.setCharAt(i,(char)(str.charAt(i-1)+(str.charAt(i)-'0')));
            }
        }
        return str.toString();
    }
}
