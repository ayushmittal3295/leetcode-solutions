class Solution {
    public int findCenter(int[][] edges) {
        int n=edges[0][0];
        int m=edges[0][1];
        int p=edges[1][0];
        int q=edges[1][1];
        if(n==p||n==q) {
            return n;
        } else {
            return m;
        }

        
    }
}