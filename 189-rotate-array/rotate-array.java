      
// class Solution {
//     public void rotate(int[] nums, int k) {

//         int n = nums.length;
//         k = k % n;

//         // 1. Reverse the entire array
//         reverse(nums, 0, n - 1);

//         // 2. Reverse the first k elements
//         reverse(nums, 0, k - 1);

//         // 3. Reverse the remaining elements
//         reverse(nums, k, n - 1);
        
//     }

//     void reverse(int[] nums, int start, int end) {
//         while (start < end) {
//             int temp = nums[start];
//             nums[start] = nums[end];
//             nums[end] = temp;

//             start++;
//             end--;
//         }
//     }
// }

    


class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public void reverse(int[] nums, int start, int end) {

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}