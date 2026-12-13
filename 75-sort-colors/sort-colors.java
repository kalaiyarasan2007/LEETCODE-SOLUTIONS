/*class Solution {
    public void sortColors(int[] nums) {
        int red=0;
        int white=0;
        int blue=0;
// first how many  red,white,blue nu calculate oanni store pannaum ;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                red++;
            }
            else if(nums[i]==1){
                white++;
            }
            else{
                blue++;
            }
    }
 //ippo first red,white,blue order la place pannum ;
        for(int i=0;i<red;i++){
            nums[i]=0;
        }
         for(int i=red;i<red+white;i++){
            nums[i]=1;
        }
         for(int i=red+white;i<nums.length;i++){
            nums[i]=2;
        }

    }
}
*/


//optimal solution;(USING Dutch national flag algorithm)

class Solution {
    public void sortColors(int[] nums) {
        int low=0;
        int mid=0;
        int high=nums.length-1;

        while(mid<=high){
            if(nums[mid]==0){
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;

                mid++;
                low++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{

                int temp=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;

                high--;
            }
        }
    }
}