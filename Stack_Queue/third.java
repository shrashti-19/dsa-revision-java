import java.util.*;

public class third{
    Stack<Integer> s1;
    Stack<Integer> minStack;
    public third() {
        s1 = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        s1.push(val);

        

        if(minStack.isEmpty() || val<= minStack.peek()){

            minStack.push(val);
        }
    }

    public void pop() {

        int top = s1.pop();

        if(top == minStack.peek()){
            minStack.pop();
        }
    }

    public int top() {
        return s1.peek();    
    }

    public int getMin() {
        return minStack.peek();
    }
}