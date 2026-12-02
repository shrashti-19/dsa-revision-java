public class five {
    public String shortestPalindrome(String s) {
        int end = s.length()-1;

        while(end>=0){
            int left=0;
            int right=end;
            boolean palindrome = true;

            while(left<right){
                if(s.charAt(left)!=s.charAt(right)){
                    palindrome = false;
                    break;
                }    
                left++;
                right--;
            }
            if(palindrome){
                break;
            }
            end--;
        }       
        String suffix = s.substring(end+1);
        String reversed = new StringBuilder(suffix).reverse().toString();
        return reversed + s;
    }
}
