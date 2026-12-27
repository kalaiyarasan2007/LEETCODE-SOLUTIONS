class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] arr= s.split(" +");
        StringBuilder ans = new StringBuilder();
        for(String word:arr){
             StringBuilder sb = new StringBuilder(word);
             sb.reverse();
             
             if(ans.length()>0){
                ans.append(" ");
                
             }
             ans.append(sb);
        }
        return ans.toString().trim();
    }
}