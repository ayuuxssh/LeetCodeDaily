class Solution {
    public int[][] findFarmland(int[][] land) {
        int []dirrow ={1,-1,0,0};
        int []dircol = {0,0,1,-1};
        int n = land.length;
        int m = land[0].length;
        boolean [][]vis = new boolean[n][m];
        List<int[]>dynamic = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(!vis[i][j] && land[i][j]==1)
                {
                    int []ans = new int[4];
                    ans[0]=i;
                    ans[1]=j;
                   bfs(i,j,land,vis,ans,dirrow,dircol);
                    dynamic.add(ans);
                }
            }
        }
        return dynamic.toArray(new int[0][]);
    }
    private void bfs(int r,int c,int [][]land,boolean[][]vis,int[]ans1,int[]dirrow,int[]dircol)
    {
        int n = land.length;
        int m = land[0].length;
        Queue<int[]>q = new LinkedList<>();
        vis[r][c]= true;
        q.add(new int[]{r,c});
        int lastcol =-1;
        int lastrow =-1;
        while(!q.isEmpty())
        {
            int[]ans = q.poll();
            int row = ans[0];
            int col = ans[1];
            lastrow = row;
            lastcol = col;
            for(int i=0;i<4;i++)
            {
                int nr = row+dirrow[i];
                int nc = col+dircol[i];

                if(nr>=0 && nr<n && nc>=0 && nc<m && land[nr][nc]==1 && !vis[nr][nc])
                {
                    q.add(new int[]{nr,nc});
                    vis[nr][nc]=true;
                }
            }
        }
        ans1[2]= lastrow;
        ans1[3]= lastcol;
         
    }
}