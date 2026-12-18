class Solution {
    public int thirdMax(int[] nums) {
   /*     Set<Integer> set  = new HashSet<>();


        for(int i : nums){
            set.add(i);
        }

        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int third=Integer.MIN_VALUE;

        for(int i=0;i<set.size();i++){
            if(nums[i]>first){
                third=second;
                second=first;
                first=set.get(i);
            }
            else if(nums[i]>second && set.get(i)!=first){
                third =second;
                second=set.get(i);
            }
            else if(nums[i]>third && nums[i]!=second && nums[i]!=first){
                third =set.get(i);
            }
        }
        if(third == Integer.MIN_VALUE && nums.length > 2){
            return Integer.MIN_VALUE;
        }

        else if (third == Integer.MIN_VALUE){
            return first;
        }





        return third;  */


    // handle by the index values ; 

      
        long first=Long.MIN_VALUE;
        long second=Long.MIN_VALUE;
        long third=Long.MIN_VALUE;
       // boolean flag = false;

        for(int i=0;i<nums.length;i++){
           
            if(nums[i]>first){
                third=(long)second;
                second=(long)first;
                first=(long)nums[i];
               // flag = true;

            }
            else if(nums[i]>second && nums[i]!=first){
                third =(long)second;
                second=(long)nums[i];
               // flag = true;
            }
            else if(nums[i]>=third && nums[i]!=second && nums[i]!=first){
                third =(long) nums[i];
               // flag = true;
            }
        }

         if(third == Long.MIN_VALUE) return (int)first;
         return (int)third;

    }
}