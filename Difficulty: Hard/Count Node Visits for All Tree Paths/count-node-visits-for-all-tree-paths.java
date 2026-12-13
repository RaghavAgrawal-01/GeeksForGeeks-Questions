class Solution{
    public ArrayList<Integer> countVisits(int n, int[][] edges, int[][] queries){
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n + 1);
        for(int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int[] e : edges)
        {
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] parent = new int[n + 1];
        int[] depth = new int[n + 1];
        int[] order = new int[n];
        boolean[] visited = new boolean[n + 1];

        int head = 0;
        int tail = 0;
        visited[1] = true;
        order[tail++] = 1;

        while(head < tail)
        {
            int u = order[head++];
            for(int v : adj.get(u))
            {
                if(!visited[v])
                {
                    visited[v] = true;
                    parent[v] = u;
                    depth[v] = depth[u] + 1;
                    order[tail++] = v;
                }
            }
        }

        int log = 18;
        int[][] up = new int[log][n + 1];
        for(int v = 1; v <= n; v++)
        {
            up[0][v] = parent[v];
        }

        for(int k = 1; k < log; k++)
        {
            for(int v = 1; v <= n; v++)
            {
                int mid = up[k - 1][v];
                up[k][v] = (mid != 0) ? up[k - 1][mid] : 0;
            }
        }

        int[] diff = new int[n + 1];
        for(int[] q : queries)
        {
            int u = q[0];
            int v = q[1];
            int lca = getLCA(u, v, depth, up, log);
            diff[u]++;
            diff[v]++;
            diff[lca]--;
            if(parent[lca] != 0)
            {
                diff[parent[lca]]--;
            }
        }

        for(int i = n - 1; i >= 1; i--)
        {
            int u = order[i];
            diff[parent[u]] += diff[u];
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for(int i = 1; i <= n; i++)
        {
            ans.add(diff[i]);
        }
        return ans;
    }

    private int getLCA(int u, int v, int[] depth, int[][] up, int log)
    {
        if(depth[u] < depth[v])
        {
            int tmp = u;
            u = v;
            v = tmp;
        }

        int diff = depth[u] - depth[v];
        for(int k = 0; k < log; k++)
        {
            if(((diff >> k) & 1) != 0)
            {
                u = up[k][u];
            }
        }

        if(u == v)
        {
            return u;
        }

        for(int k = log - 1; k >= 0; k--)
        {
            if(up[k][u] != up[k][v])
            {
                u = up[k][u];
                v = up[k][v];
            }
        }

        return up[0][u];
    }
}