public class third{
    public String reverseWords(String s) {
        String[]words = s.trim().split("\\s+");
        String result = "";

        for(int i=words.length-1 ; i>=0 ; i--){
            String currentWord = words[i];

            if(result.isEmpty()){
                result+=currentWord;
            }else{
                result+=" " + currentWord;
            }
        }
        return result;
    }
}