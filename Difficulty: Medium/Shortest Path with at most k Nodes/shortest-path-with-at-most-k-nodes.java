class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        if(src == dst) {
            return 0;
        }
        int inf = (int) 1e9;
        int[] dist = new int[V];
        Arrays.fill(dist, inf);
        dist[src] = 0;
        for(int step = 0; step <= k; step++)
        {
            int[] nxtDist = Arrays.copyOf(dist, V);
            for(int[] e : edges)
            {
                int u = e[0];
                int v = e[1];
                int w = e[2];
                if(dist[u] != inf && dist[u] + w < nxtDist[v]) {
                    nxtDist[v] = dist[u] + w;
                }
            }
            dist = nxtDist;
        }
        return dist[dst] == inf ? -1 : dist[dst];
    }
}