import java.util.*;

public class four{
    public int countRev(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0 ; i<s.length(); i++){
            char c = s.charAt(i);

            if(c=='('){
                stack.push(c);
            }
            if(!stack.isEmpty() && stack.peek()=='('){
                stack.pop();
            }else{
                stack.push(c);
            }
        }
        int open=0;
        int close=0;

        while(!stack.isEmpty()){
            char ch = stack.pop();
            if(ch=='('){
                open++;
            }else{
                close++;
            }
        }
        int reversals = (close+1)/2 + (open+1)/2;

        return reversals;
    }
}