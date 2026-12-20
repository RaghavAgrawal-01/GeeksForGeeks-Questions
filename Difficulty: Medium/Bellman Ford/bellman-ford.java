class Solution
{
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src)
    {
        final int INF = 100000000;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for(int i = 0; i < V - 1; i++)
        {
            boolean updated = false;
            for(int[] e : edges)
            {
                int u = e[0];
                int v = e[1];
                int w = e[2];
                if(dist[u] != INF && dist[u] + w < dist[v])
                {
                    dist[v] = dist[u] + w;
                    updated = true;
                }
            }
            if(!updated)
            {
                break;
            }
        }

        for(int[] e : edges)
        {
            int u = e[0];
            int v = e[1];
            int w = e[2];
            if(dist[u] != INF && dist[u] + w < dist[v])
            {
                ArrayList<Integer> negCycle = new ArrayList<>();
                negCycle.add(-1);
                return negCycle;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(V);
        for(int d : dist)
        {
            ans.add(d);
        }
        return ans;
    }
}