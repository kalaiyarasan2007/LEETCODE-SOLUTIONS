class Solution {
    public int[] rearrangeArray(int[] nums) {
        //first using array list for easy and 2 list;
        ArrayList <Integer> positive =new ArrayList<>();
        ArrayList <Integer> negative =new ArrayList<>();

        //2 list use panni possitive and neative ahh separete pannaum;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                positive.add(nums[i]);
            }
            else{
                negative.add(nums[i]);
            }
        }
            // pointers ipo  use pannni namba possitiv eand negative nu mathi amthi podalam;

            int p=0;
            int n=0;
            int k=0;

        while(p<positive.size() && n<negative.size()){
            //positive
            nums[k]=positive.get(p);// inga ipadi  kila increment potalum illa nums[k++]=nums[p++];
            k++;
            p++;       //ipadi eluthunalim same line decrese panum;
           
           //negative
            nums[k++]=negative.get(n++);
        }
        while(p<positive.size()){
            nums[k++]=positive.get(p);
        }
        while(n<negative.size()){
            nums[k++]=negative.get(n++);
        }
return nums;
    }
}