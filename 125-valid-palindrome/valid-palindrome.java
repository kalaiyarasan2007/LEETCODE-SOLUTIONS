// class Solution {
//     public boolean isPalindrome(String s) {
//          String rev=" ";
//          for(int i=s.length()-1;i>=0;i--){
//             rev=rev+s.charAt(i);

//          }

//          if(s.toLowerCase().equals(rev.toUpperCase())){
//             return true;
//          }
//          return false;
//     }
// }


 class Solution {
     public boolean isPalindrome(String s) {

        int left=0;
        int right=s.length()-1;

        while(left<right){
            char l =s.charAt(left);
            char r=s.charAt(right);
            if(!Character.isLetterOrDigit(l)){
                left++;
            }
                else if(!Character.isLetterOrDigit(r)){
                    right--;
            }
            else{
                if(Character.toLowerCase(l) != Character.toLowerCase(r)){
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
     }
 }