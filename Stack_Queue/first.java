import java.util.Stack;

public class first {
    public boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();
        int n = str.length();

        for(int i=0 ; i<n ; i++){
            char ch = str.charAt(i);

            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }else{
                if(!stack.isEmpty() &&
                  ((ch==')' && stack.peek()=='(') || (ch=='}' && stack.peek()=='{')
                  || (ch==']' && stack.peek()=='[')
                  ))
                {
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
