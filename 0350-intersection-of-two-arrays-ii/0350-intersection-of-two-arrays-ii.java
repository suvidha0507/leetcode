class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i=0, j=0, a=nums1.length, b=nums2.length, n=a+b;
        List<Integer> l= new ArrayList<>();
        while(i<a && j<b){
            if(nums1[i]== nums2[j]){
                l.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j]){
                i++;
            }
            else
                j++;
        }
        int[] ans= new int[l.size()];
        for(int x=0; x<l.size(); x++)
            ans[x]= l.get(x);
        return ans;
    }
}