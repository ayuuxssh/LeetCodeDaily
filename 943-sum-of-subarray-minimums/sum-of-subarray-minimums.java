class Solution {
    final int mod = (int)1e9+7;
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        Stack<Integer>st = new Stack<>();
        Stack<Integer>st1 = new Stack<>();
        int []pse = new int[n];
        int []nse = new int[n];
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && arr[st.peek()]>arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                pse[i]=-1;
            }
            else
            {
                pse[i] = st.peek();
            }
            st.push(i);
        }
          for(int i=n-1;i>=0;i--)
        {
            while(!st1.isEmpty() && arr[st1.peek()]>=arr[i])
            {
                st1.pop();
            }
            if(st1.isEmpty())
            {
                nse[i]=n;
            }
            else
            {
                nse[i] = st1.peek();
            }
            st1.push(i);
        }

        long sum =0L;
        for(int i=0;i<n;i++)
        {
            int left = i-pse[i];
            int right = nse[i]-i;
            sum=(sum+(((long)(left*right)%mod)*arr[i])%mod)%mod;
        }
        return (int)sum;
    }
}