class Solution {
    public int dominantIndex(int[] nums) {
        int m=0, i;
        for(i=0; i<nums.length; i++)
            if(nums[i]>nums[m])
                m= i;
        for(i=0; i<nums.length; i++)
            if(m!= i && nums[m]<2*nums[i])
                return -1;
        return m;
    }
}