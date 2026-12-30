class Solution {
    public int rev(int n){
        int r=0;
        while(n>0){
            int d= n%10;
            r= r*10+d;
            n/=10;
        }
        return r;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer> s= new HashSet<>();
        for(int n: nums)
            s.add(n);
        for(int n: nums){
            if(!s.contains(rev(n)))
                return n;
        }
        return -1;
    }
}