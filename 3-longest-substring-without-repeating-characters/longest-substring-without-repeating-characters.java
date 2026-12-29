// class Solution {
//     public int lengthOfLongestSubstring(String s) {

//          HashSet<Character> set = new HashSet<>();
//          int left=0;
//          int max=0;

//          for(int right=0;right<s.length();right++){

//             while(set.contains(s.charAt(right))){
//                 set.remove(s.charAt(left));
//                 left++;
//             }
//             set.add(s.charAt(right));

//             int length=right-left+1;
//             max=Math.max(max,length);

//          }
//        return max;
//     }
// }

 class Solution {
    public int lengthOfLongestSubstring(String s) {
        ArrayList<Character>list=new ArrayList<>();
        int start=0;
        int end=0;
        int max=0;

        while(end<s.length()){
            if(!list.contains(s.charAt(end))){
                list.add(s.charAt(end));
                end++;
                max=Math.max(max,list.size());
            }
            else{
                list.remove(Character.valueOf(s.charAt(start)));
                start++;
            }

        }
        return max;
    }
 }