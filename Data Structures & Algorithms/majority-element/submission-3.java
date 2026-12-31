class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int a=0;a<nums.length;a++) {
            map.put(nums[a],map.getOrDefault(nums[a],1)+1);
            if(map.get(nums[a])-1>nums.length/2) {
                count = nums[a];
                break;
            }
        }
        return count;
    }
}