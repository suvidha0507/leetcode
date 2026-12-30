class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int r=source[0], c=source[1], er= target[0], ec=target[1];
        if(r==er && c==ec)
            return 0;
        if(r==er || c==ec)
            return 1;
        int dr= Math.abs(r-er), dc=Math.abs(c-ec);
        if(dr==dc)
            return 1;
        return 2;
    }
}