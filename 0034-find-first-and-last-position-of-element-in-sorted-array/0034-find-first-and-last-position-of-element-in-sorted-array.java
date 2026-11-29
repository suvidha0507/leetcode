class Solution {
    public int[] searchRange(int[] nums, int target) {
        return new int[] {find(nums, target, true), find(nums, target, false)};
    }
    public int find(int[] num, int t, boolean f){
        int l=0, h=num.length-1, ans=-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(num[m]==t){
                ans=m;
                if(f)
                    h=m-1;
                else
                    l= m+1;
            }
            else if(num[m]<t)
                l=m+1;
            else
                h=m-1;
        }
        return ans;
    }
}