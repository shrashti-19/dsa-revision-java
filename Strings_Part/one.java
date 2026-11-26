
public class one {
    public String longestCommonPrefix(String[] str) {
        //your code goes here
        if(str.length == 0) return "";
        if(str.length == 1) return str[0];
        String prefix = str[0];
        for(int i=1 ; i<str.length ; i++){
            //loop over characters of String
            for(int j=0 ; j<prefix.length() && j<str[i].length(); j++){
                if(prefix.charAt(j)!=str[i].charAt(j)){
                    prefix =  prefix.substring(0,j);
                    break;
                }
            }
            // no mismatching occurs
            prefix = prefix.substring(0, Math.min(prefix.length(), str[i].length()));
        }
        return prefix;
    }
}
