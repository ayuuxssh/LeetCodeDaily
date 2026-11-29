class Solution {
    class DisjointSet {
        int[] size, parent;

        DisjointSet(int n) {
            size = new int[n + 1];
            parent = new int[n + 1];
            Arrays.fill(size, 1);
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
            }
        }

        public int findUltP(int node) {
            if (node == parent[node]) {
                return node;
            }

            return parent[node] = findUltP(parent[node]);
        }

        public void Union(int u, int v) {
            int pu = findUltP(u);
            int pv = findUltP(v);
            if (pu == pv) {
                return;
            }
            if (size[pu] < size[pv]) {
                parent[pu] = pv;
                size[pv] += size[pu];
            } else {
                parent[pv] = pu;
                size[pu] += size[pv];
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DisjointSet ds = new DisjointSet(n);
       
        int w = requests.length;
        boolean[] ans = new boolean[w];
        for (int i = 0; i < w; i++) {
            int u = ds.findUltP(requests[i][0]);
            int v = ds.findUltP(requests[i][1]);

            boolean check = true;
            if(u!=v)
            {
           for(int []it:restrictions)
           {
            int x = ds.findUltP(it[0]);
            int y = ds.findUltP(it[1]);
             if(x==u && y==v ||  x==v && y==u)
             {
                check = false;
                break;
             }
           }
           }
           if(check)
           {
            ds.Union(u,v);
           }
           ans[i]=check;
        }
        return ans;
    }
}