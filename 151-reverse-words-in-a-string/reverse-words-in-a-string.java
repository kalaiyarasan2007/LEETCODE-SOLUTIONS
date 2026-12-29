
class Solution {
    public String reverseWords(String s) {

        String[] words = s.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            sb.append(words[i]);

            if (i != 0) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}


// class Solution {
//     public String reverseWords(String s) {

//         // using split to spalit the str,,,,
//         String[] ans=s.split(" +");
//         //string buildeer create panniko athula reverse opreaion use pannikalam ;
//         StringBuilder sb=new StringBuilder();
//         //last la iruthu ellam words um ithu la add akanum  ;
//         for(int i=ans.length-1;i>=0;i--){
//               sb.append(ans[i]);
//               //space vitu add pannaum 
//               sb.append(" ");
//         }
//        //un wanted space trim panni add pannaum ;
//        return sb.toString().trim();
       
//     }
// }