class Solution {
    public int pivotIndex(int[] nums) {
        //first lest and right sum and  total array...
        int leftsum=0;
        int rightsum=0;
        int totalsum=0;

        for(int i=0;i<nums.length;i++){
            totalsum=totalsum+nums[i];
        }

for(int i=0;i<nums.length;i++){
        rightsum=totalsum-leftsum-nums[i];

        if(rightsum==leftsum){
            return i;
        }
        leftsum+=nums[i];
}
return -1;
    }
}