class Solution
{
    public int findMaxFlow(int V, int[][] edges)
    {
        int n = V + 1;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>(n);
        for(int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int[] e : edges)
        {
            int u = e[0];
            int v = e[1];
            int w = e[2];
            int fwdIdx = adj.get(u).size();
            int revIdx = adj.get(v).size();
            adj.get(u).add(new int[]{v, revIdx, w});
            adj.get(v).add(new int[]{u, fwdIdx, 0});
        }

        int[] level = new int[n];
        int[] ptr = new int[n];
        long maxFlow = 0L;

        while(bfs(1, V, adj, level))
        {
            Arrays.fill(ptr, 0);
            while(true)
            {
                int pushed = dfs(1, V, Integer.MAX_VALUE, adj, level, ptr);
                if(pushed == 0)
                {
                    break;
                }
                maxFlow += pushed;
            }
        }

        return (int) maxFlow;
    }

    private boolean bfs(int s, int t, ArrayList<ArrayList<int[]>> adj, int[] level)
    {
        Arrays.fill(level, -1);
        level[s] = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(s);

        while(!q.isEmpty())
        {
            int u = q.poll();
            for(int[] edge : adj.get(u))
            {
                int v = edge[0];
                int cap = edge[2];
                if(cap > 0 && level[v] == -1)
                {
                    level[v] = level[u] + 1;
                    q.offer(v);
                }
            }
        }

        return level[t] != -1;
    }

    private int dfs(int u, int t, int pushed, ArrayList<ArrayList<int[]>> adj, int[] level, int[] ptr)
    {
        if(pushed == 0 || u == t)
        {
            return pushed;
        }

        ArrayList<int[]> list = adj.get(u);
        for(; ptr[u] < list.size(); ptr[u]++)
        {
            int[] edge = list.get(ptr[u]);
            int v = edge[0];
            int rev = edge[1];
            int cap = edge[2];

            if(cap > 0 && level[v] == level[u] + 1)
            {
                int tr = dfs(v, t, Math.min(pushed, cap), adj, level, ptr);
                if(tr > 0)
                {
                    edge[2] -= tr;
                    adj.get(v).get(rev)[2] += tr;
                    return tr;
                }
            }
        }

        return 0;
    }
}