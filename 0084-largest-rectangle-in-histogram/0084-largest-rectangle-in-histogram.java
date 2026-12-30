class Solution {
    public int[] prev(int[] a, int n){
        Stack<Integer> s= new Stack<>();
        int[] p= new int[n];
        for(int i=0; i<n; i++){
            while(!s.isEmpty() && a[s.peek()]>=a[i])
                s.pop();
            if(s.isEmpty())
                p[i]= -1;
            else
                p[i]= s.peek();
            s.push(i);
        }
        return p;
    }
    public int[] next(int[] a, int n){
        Stack<Integer> s= new Stack<>();
        int[] ne= new int[n];
        Arrays.fill(ne, n);
        for(int i=0; i<n; i++){
            while(!s.isEmpty() && a[s.peek()]>= a[i]){
                int ind= s.peek();
                s.pop();
                ne[ind]= i;
            }
            s.push(i);
        }
        return ne;
    }
    public int largestRectangleArea(int[] heights) {
        int n= heights.length;
        int[] p=new int[n], ne= new int[n];
        p= prev(heights, n);
        ne= next(heights, n);
        int max=0;
        for(int i=0; i<n; i++){
            int w= ne[i]-p[i]-1;
            int area= heights[i]*w;
            max= Math.max(max, area);
        }
        return max;
    }
}