class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=left;i<=right;i++){
            int num=i;
            boolean ans=true;
            while (num!=0){
                int digit=num%10;
                if(digit==0 || i%digit!=0){
                  ans=false;
                  break;
                }
               num=num/10;
               
            }
            if(ans){
                result.add(i);
            }
            
        }
        return result;
    }
}