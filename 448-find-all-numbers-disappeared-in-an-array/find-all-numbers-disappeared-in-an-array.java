// class Solution {
//     public List<Integer> findDisappearedNumbers(int[] nums) {
//         List<Integer> result = new ArrayList<>();

//         for(int i = 1; i <= nums.length; i++) {

//             boolean found = false;

//             for(int j = 0; j < nums.length; j++) {
//                 if(nums[j] == i) {
//                     found = true;
//                 }
//             }

//            if(found == false) {
//     result.add(i);
// }

//         }

//         return result;
//     }
// }

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> result = new ArrayList<>();

        boolean[] seen = new boolean[nums.length + 1];

        // Step 1: ellathaium array la poduren
        for (int i = 0; i < nums.length; i++) {
            seen[nums[i]] = true;
        }

        // Step 2:missing ahh kandu pudikuren
        for (int i = 1; i <= nums.length; i++) {
            if (seen[i] == false) {
                result.add(i);
            }
        }

        return result;
    }
}