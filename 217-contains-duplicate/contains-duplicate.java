// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         boolean s=false;
//         for(int i=0;i<nums.length;i++){
//             for(int j=i+1;j<nums.length;j++){
//             if(nums[i]==nums[j]){
//                        s=true;
//                        break;
//             }
//         }
                   
//     }
//     return s;
// }
// }


// class Solution {
//      public boolean containsDuplicate(int[] nums) {
//         int[] freq= new int[(int)Math.pow(10,5)+1];
//         for (int i=0;i<nums.length;i++){
//             if(freq[nums[i]]==0){
//                 freq[nums[i]]++;
//             }else{
//                 return true;
//             }
//         }
//         return false;
//      }
// }


// class Solution {
//      public boolean containsDuplicate(int[] nums) {
//         HashSet<Integer> result=new HashSet<>();

//         for(int i=0;i<nums.length;i++){
//             if(result.contains(nums[i])){
//                 return true;
//             }
//             result.add(nums[i]);
//         }
//         return false;
//      }
// }

class Solution {
      public boolean containsDuplicate(int[] nums) {
          HashSet<Integer> result=new HashSet<>();
          for(int num:nums){
             if(result.contains(num)){
                 return true;
            }
            result.add(num);
       }
        return false;
     }    

      
}
