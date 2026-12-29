// class Solution {
//     public int[] sortedSquares(int[] nums) {
//         int[] ans = new int[nums.length];

//         for (int i = 0; i < nums.length; i++) {

//             ans[i] = nums[i] * nums[i];

//         }

//         Arrays.sort(ans);

//         return ans;

//     }
// }

class Solution {
    public int[] sortedSquares(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int[] ans = new int[nums.length];
        int k = nums.length - 1;

        while (l <= r) {
            if (Math.abs(nums[l]) > Math.abs(nums[r])) {
                ans[k] = nums[l] * nums[l];
                l++;

            } else {
                ans[k] = nums[r] * nums[r];
                r--;
            }
            k--;
        }

        return ans;
    }
}