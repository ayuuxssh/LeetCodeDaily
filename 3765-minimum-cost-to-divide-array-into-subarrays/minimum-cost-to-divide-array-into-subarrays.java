class Solution {
    long []dp;
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long []prefixnums = new long[n];
        long []prefixcost = new long[n];
        prefixnums[0]= nums[0];
        prefixcost[0]= cost[0];
        for(int i=1;i<n;i++)
        {
            prefixnums[i]= prefixnums[i-1]+nums[i];
            prefixcost[i]=prefixcost[i-1]+cost[i];
        }
        long totalcost = prefixcost[n-1];
        dp = new long[n];
            Arrays.fill(dp,-1);

         return minimumCost(prefixnums,prefixcost,k,0,totalcost);
    }

    private long minimumCost(long[]prefixnums,long[]prefixcost,int k,int index,long totalcost)
    {
        if(index>=prefixnums.length)
        {
            return 0;
        }
        long ans = Long.MAX_VALUE;
        if(dp[index]!=-1)
        {
            return dp[index];
        }
        for(int w= index;w<prefixnums.length;w++)
        {
            long multiply = (index==0)?prefixcost[w]:prefixcost[w]-prefixcost[index-1];
            long current = (prefixnums[w]+(long)k)*(multiply);
            long shift = (long)k*(totalcost-prefixcost[w]);
            long costs = current+shift+minimumCost(prefixnums,prefixcost,k,w+1,totalcost);
            ans = Math.min(ans,costs);
        }
        return  dp[index]=ans;
    }
}