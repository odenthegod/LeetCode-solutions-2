class Solution {
    public int findCenter(int[][] edges) {
        int ans=0;
        for(int i=0;i<edges[0].length;i++){
            if(edges[0][0]==edges[1][i]){
                ans= edges[1][i];
                break;
            }
            if(edges[0][1]==edges[1][i]){
                ans= edges[1][i];
                break;
            }
        }
        return ans;
    }
}