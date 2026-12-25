
// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {

//         Arrays.sort(nums1);
//         Arrays.sort(nums2);

//         int i = 0;
//         int j = 0;

//         ArrayList<Integer> result = new ArrayList<>();

//         while (i < nums1.length && j < nums2.length) {

//             if (nums1[i] < nums2[j]) {
//                 i++;
//             }
//             else if (nums1[i] > nums2[j]) {
//                 j++;
//             }
//             else {
//                 if (result.isEmpty() ||
//                     result.get(result.size() - 1) != nums1[i]) {

//                     result.add(nums1[i]);
//                 }

//                 i++;
//                 j++;
//             }
//         }

//         int[] ans = new int[result.size()];

//         for (int k = 0; k < result.size(); k++) {
//             ans[k] = result.get(k);
//         }

//         return ans;
//     }
// }

class Solution {
     public int[] intersection(int[] nums1, int[] nums2) {
          HashSet<Integer> set = new HashSet<>();
          for(int num:nums1){
            set.add(num);
          }
          ArrayList<Integer>result=new ArrayList<>();

          for(int num:nums2){
            if(set.contains(num)){
                result.add(num);
                set.remove(num);
            }
          }

       int[] ans = new int[result.size()];

         for (int k = 0; k < result.size(); k++) {
             ans[k] = result.get(k);
         }

        return ans;
     }
}
