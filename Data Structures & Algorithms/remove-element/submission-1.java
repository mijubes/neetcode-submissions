class Solution {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        int[] temp = new int[nums.length];
        int index = 0;
        for(int a=0;a<nums.length;a++) {
            if(nums[a]!=val) {
                temp[index] = nums[a];
                index++;
                count++;
            }
        }

        for(int a=0;a<nums.length;a++) {
            nums[a] = temp[a];
        }
        //System.out.println(index);
        return count;
    }
}