class Solution{
    public int countPaths(ArrayList<ArrayList<ArrayList<Integer>>> adj){
        int n = adj.size();
        if(n == 0)
        {
            return 0;
        }
        if(n == 1)
        {
            return 1;
        }

        long[] dist = new long[n];
        long[] ways = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0L;
        ways[0] = 1L;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0L, 0L});

        while(!pq.isEmpty())
        {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];

            if(d > dist[u])
            {
                continue;
            }

            for(ArrayList<Integer> edge : adj.get(u))
            {
                int v = edge.get(0);
                long t = edge.get(1);
                long nd = d + t;

                if(nd < dist[v])
                {
                    dist[v] = nd;
                    ways[v] = ways[u];
                    pq.offer(new long[]{nd, v});
                }
                else if(nd == dist[v])
                {
                    ways[v] += ways[u];
                }
            }
        }

        if(dist[n - 1] == Long.MAX_VALUE)
        {
            return 0;
        }
        return (int) ways[n - 1];
    }
}