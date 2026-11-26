public class two {
    public String countAndSay(int n){
        if(n==1) return "1";
        String current = "1";

        for(int i=1 ;  i<n  ; i++){
            String next = "";
            int j=0;

            while(j<current.length()){
                char digit = current.charAt(j);
                int count = 0;

                while(j<current.length() && current.charAt(j)==digit){
                    count++;
                    j++;
                }
                next+=count + "" + digit;
            }
            current = next;
        }
        return current;
    }
}
