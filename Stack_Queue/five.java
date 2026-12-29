import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        int n = asteroids.length;

        for(int i=0 ; i<n ; i++){
            boolean destroyed = false;
            if(asteroids[i]>0){
                stack.push(asteroids[i]);
            }else{
                
                while(!stack.isEmpty() && stack.peek()>0){

                    //case 1: stack.peek() -> smaller ->collide
                    if(stack.peek()< Math.abs(asteroids[i])){
                        stack.pop();
                    }
                    //case 2: both are equal both destroyed
                    else if(stack.peek()==Math.abs(asteroids[i])){
                        stack.pop();
                        destroyed = true;
                        break;
                    }else{
                        //case 3: top is bigger so current asteriod will be destroyed
                        destroyed = true;
                        break;
                    }
                }
                if(destroyed== false){
                    stack.push(asteroids[i]);
                }
            }
        }
        int[] result = new int[stack.size()];
        for(int i=0 ; i<result.length ; i++){
            result[i] = stack.get(i);
        }
        return result;
    }
}