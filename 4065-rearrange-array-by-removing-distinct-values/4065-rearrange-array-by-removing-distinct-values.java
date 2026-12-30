class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n= nums.length, k=0;
        int[] ans= new int[n], f= new int[105];
        for(int i: nums)
            f[i]++;
        while(k<n){
            for(int i=0; i<101; i++){
                if(f[i]>0){
                    ans[k++]=i;
                    f[i]--;
                }
            }
        }
        return ans;
    }
}