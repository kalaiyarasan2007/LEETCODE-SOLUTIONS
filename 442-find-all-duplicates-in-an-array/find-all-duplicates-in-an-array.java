class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer>ans  = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(ans.contains(nums[i])){
                list.add(nums[i]);
            }
            else{
                ans.add(nums[i]);
            }
        }
        Collections.sort(list);
        return list;
    }
}