class Solution
{
    public long minWeight(int n, int[][] edges, int[] nodes)
    {
        if(nodes.length <= 1)
        {
            return 0L;
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n + 1);
        for(int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
        }

        int[] deg = new int[n + 1];
        for(int[] e : edges)
        {
            int a = e[0];
            int b = e[1];
            adj.get(a).add(b);
            adj.get(b).add(a);
            deg[a]++;
            deg[b]++;
        }

        boolean[] important = new boolean[n + 1];
        for(int x : nodes)
        {
            important[x] = true;
        }

        boolean[] removed = new boolean[n + 1];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i = 1; i <= n; i++)
        {
            if(deg[i] == 1 && !important[i])
            {
                q.offer(i);
            }
        }

        while(!q.isEmpty())
        {
            int u = q.poll();
            removed[u] = true;
            for(int v : adj.get(u))
            {
                if(!removed[v])
                {
                    deg[v]--;
                    if(deg[v] == 1 && !important[v])
                    {
                        q.offer(v);
                    }
                }
            }
        }

        long ans = 0L;
        for(int[] e : edges)
        {
            int a = e[0];
            int b = e[1];
            if(!removed[a] && !removed[b])
            {
                ans += Math.abs((long) a - b);
            }
        }

        return ans;
    }
}