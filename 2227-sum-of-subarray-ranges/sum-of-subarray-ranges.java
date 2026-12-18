class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum =0L;
        for(int i=0;i<n;i++)
        {
            int mini = Integer.MAX_VALUE;
            int maxi = Integer.MIN_VALUE;
            for(int j=i;j<n;j++)
            {
             mini = Math.min(mini,nums[j]);
             maxi = Math.max(maxi,nums[j]);
             sum+=(long)(maxi-mini);
            }
        }
        return sum;
    }
}