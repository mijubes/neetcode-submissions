class Solution {
    public int[] twoSum(int[] nums, int target) {
        //60.90% runtime 12/27/2026
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        int[] ans = new int[2];
        for(int index=0;index<nums.length;index++) {
            if(!map.containsKey(nums[index]))
                map.put(nums[index],index);
            if(map.containsKey(target-nums[index]) && index!=map.get(target-                nums[index])) 
            {
                ans[0] = map.get(target-nums[index]);
                ans[1] = index;
                break;
            }
        }    

        return ans;
    }
}
