class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->{
            if(a[1]==b[1])
            {
                return Integer.compare(a[0],b[0]);
            }
            return Integer.compare(a[1],b[1]);
        });
        int ans =1;
        int start =intervals[0][0];
        int end = intervals[0][1];
        int n = intervals.length;
        for(int i=1;i<n;i++)
        {
           if(intervals[i][0]>=end)
           {
             ans++;
             start = intervals[i][0];
             end = intervals[i][1];
           }
        }
        return n-ans;
    }
}