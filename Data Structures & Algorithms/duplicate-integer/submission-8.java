class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        for(int a=0;a<nums.length-1;a++)
            if(nums[a]==nums[a+1])
                return true;
        return false;
    }
}