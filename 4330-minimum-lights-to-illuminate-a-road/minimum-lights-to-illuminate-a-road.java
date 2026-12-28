class Solution {
    public int minLights(int[] lights) {
        int n= lights.length;
       int []diff = new int[n+1];
        int count =0;
        int count1=0;
        for(int i=0;i<n;i++)
        {
            if(lights[i]>0)
            {
               int left = Math.max(0,i-lights[i]);
                int right = Math.min(n-1,i+lights[i]);
                diff[left]++;
                diff[right+1]--;
            }
        }
        int curr =0;
        int gap=0;
        int extra=0;
        for(int i=0;i<n;i++)
        {
            curr+=diff[i];
            if(curr==0)
            {
                gap++;
            }
            else
            {
                if(gap>0)
                {
                    extra+=(gap+2)/3;
                    gap=0;
                }
            }
        }
      if(gap>0)
      {
          extra+=(gap+2)/3;
      }
        return extra;
        
    }
}