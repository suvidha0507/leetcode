class Solution {
    public int triangleNumber(int[] nums) {
        if(nums.length<3)
            return 0;
        Arrays.sort(nums);
        int c=0, n=nums.length;
        for(int k=n-1; k>=2; k--){
            int i=0, j=k-1;
            while(i<j){
                if(nums[i]+nums[j]>nums[k]){
                    c+= j-i;
                    j--;
                }
                else
                    i++;
            }
        }
        return c;
    }
}