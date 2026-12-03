// public class five {
//     public String shortestPalindrome(String s) {
//         int end = s.length()-1;

//         while(end>=0){
//             int left=0;
//             int right=end;
//             boolean palindrome = true;

//             while(left<right){
//                 if(s.charAt(left)!=s.charAt(right)){
//                     palindrome = false;
//                     break;
//                 }    
//                 left++;
//                 right--;
//             }
//             if(palindrome){
//                 break;
//             }
//             end--;
//         }       
//         String suffix = s.substring(end+1);
//         String reversed = new StringBuilder(suffix).reverse().toString();
//         return reversed + s;
//     }
// }
public class five{
public String shortestPalindrome(String s) {
        String reverse = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + reverse;
        int[]lps = buildLPS(combined);

        int longestPrefix = lps[combined.length()-1];
        String suffix = s.substring(longestPrefix);
        return new StringBuilder(suffix).reverse().toString() + s;
    }
    private int[] buildLPS(String s){
        int n = s.length();
        int len = 0;
        int[] lps = new int[n];
        
        int i=1;
        while(i<n){
            if(s.charAt(i)==s.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }else{
                if(len!=0){
                    len = lps[len-1];

                }else{
                    lps[i]=0;
                    i++;
                }
            }
        }
        return lps;
    }
}