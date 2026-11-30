public class third{
    public String reverseWords(String s) {
        Stack<String> stack = new Stack<>();
        String[] words = s.trim().split("\\s+");

        for(int i=0 ; i<words.length ; i++){
            String word = words[i];
            stack.push(word);    
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            String word = stack.pop();
            if(sb.isEmpty()){
                sb.append(word);
            }else{
                sb.append(" ");
                sb.append(word);
            }
        }
        return sb.toString();
    }
}