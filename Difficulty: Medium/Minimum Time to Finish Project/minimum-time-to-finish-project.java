class Solution
{
    public int minTime(int[] duration, int[][] dependencies)
    {
        int n = duration.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n);
        for(int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }
        int[] inDeg = new int[n];
        for(int[] dep : dependencies)
        {
            int u = dep[0];
            int v = dep[1];
            adj.get(u).add(v);
            inDeg[v]++;
        }
        long[] dp = new long[n];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < n; i++)
        {
            dp[i] = duration[i];
            if(inDeg[i] == 0)
            {
                q.offer(i);
            }
        }
        int processed = 0;
        while(!q.isEmpty())
        {
            int u = q.poll();
            processed++;
            for(int v : adj.get(u))
            {
                long candidate = dp[u] + duration[v];
                if(candidate > dp[v])
                {
                    dp[v] = candidate;
                }
                inDeg[v]--;
                if(inDeg[v] == 0)
                {
                    q.offer(v);
                }
            }
        }
        if(processed < n)
        {
            return -1;
        }
        long ans = 0L;
        for(int i = 0; i < n; i++)
        {
            if(dp[i] > ans)
            {
                ans = dp[i];
            }
        }
        return (int) ans;
    }
}