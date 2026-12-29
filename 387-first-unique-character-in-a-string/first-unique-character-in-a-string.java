class Solution {
    public int firstUniqChar(String s) {

        
        //first ella value kum frequency find pannaum 
        int[] freq = new int[26];

        char[] arr=s.toCharArray();
        for(char c:arr){
            freq[c-'a']++;/// intha line enna pannum element oda index ahh kadupidikum example leetcode la l- la eduthu athoda ascii value ahh a- asci value kudu minise panni freq find pannum;
        }
        // enthe elment frq 1 nu check panni antha elemnt oda index priwnt pannaum;
        for(int i=0;i<arr.length;i++){
            if(freq[arr[i]-'a']==1){/// inga athemari panni ethoda freq  1 iruko atha print pannaum ;
                return i;
            }
        }
        return -1;
    }
}