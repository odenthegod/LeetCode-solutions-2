class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n=gas.length;
        int gas_p=0;
        for(int i=0;i<n;i++){
            gas_p+=gas[i];
        }
        int cost_p=0;
        for(int i=0;i<n;i++){
            cost_p+=cost[i];           
        }
        if(gas_p<cost_p) return -1;
        int ans=0,idx=0;
        for(int i=0;i<n;i++){
            ans+=gas[i]-cost[i];
            if(ans<0){
                idx=i+1;
                ans=0;
            }
        }
        return idx;
    }
}