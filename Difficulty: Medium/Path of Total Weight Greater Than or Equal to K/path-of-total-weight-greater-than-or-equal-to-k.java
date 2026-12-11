class Solution
{
    public boolean pathMoreThanK(int V, int[][] edges, int k)
    {
        if(k <= 0)
        {
            return true;
        }

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>(V);
        for(int i = 0; i < V; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int[] e : edges)
        {
            int u = e[0];
            int v = e[1];
            int w = e[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] visited = new boolean[V];
        visited[0] = true;
        return dfs(0, 0L, k, adj, visited);
    }

    private boolean dfs(int u, long curWeight, long k, ArrayList<ArrayList<int[]>> adj, boolean[] visited)
    {
        if(curWeight >= k)
        {
            return true;
        }

        for(int[] edge : adj.get(u))
        {
            int v = edge[0];
            int w = edge[1];
            if(!visited[v])
            {
                visited[v] = true;
                if(dfs(v, curWeight + w, k, adj, visited))
                {
                    return true;
                }
                visited[v] = false;
            }
        }

        return false;
    }
}