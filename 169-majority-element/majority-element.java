// Using MOOR's Voting Algorithm optimal code 
//brute and better gfg la iruku ....
class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int element=0;
//ellrum evalo votes nu first pakanum 
//ellam elaments check panni last element ahh find pannum 
        for(int i=0;i<nums.length;i++){
            if(count==0){
                count=1;
                element=nums[i];
            }
            else if(nums[i]==element){
                count++;
            }
            else{
                count--;
            }
        }
      //  find panna element array la evelo vati irukunu pakanum 

int count1=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==element){
                count1++;
            }
        }
        //majaority element conditon ahh check pannum 
        if(count1>nums.length/2){
            return element;
        }
        return -1;
    }
}