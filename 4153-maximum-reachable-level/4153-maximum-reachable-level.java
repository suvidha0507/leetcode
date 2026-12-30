class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100){
            int c= x<70 ? fastRate : slowRate;
            if(t<c)
                break;
            x++;
            t-=c;
        }
        return x;
    }
}