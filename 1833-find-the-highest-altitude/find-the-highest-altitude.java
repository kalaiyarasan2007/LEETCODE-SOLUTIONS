class Solution {
    public int largestAltitude(int[] gain) {
        int att=0;
        int max=0;
        for(int i=0;i<gain.length;i++){
           att=att+gain[i];
           if(att > max){
             max = att;
             }
        }
        return max;
    }
}