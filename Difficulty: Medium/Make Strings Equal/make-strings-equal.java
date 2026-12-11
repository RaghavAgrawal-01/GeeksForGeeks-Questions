class Solution
{
    public int minCost(String s, String t, char[][] transform, int[] cost)
    {
        long inf = 1000000000L;
        long[][] dist = new long[26][26];

        for(int i = 0; i < 26; i++)
        {
            for(int j = 0; j < 26; j++)
            {
                dist[i][j] = inf;
            }
            dist[i][i] = 0L;
        }

        for(int i = 0; i < transform.length; i++)
        {
            int u = transform[i][0] - 'a';
            int v = transform[i][1] - 'a';
            long w = cost[i];
            if(w < dist[u][v])
            {
                dist[u][v] = w;
            }
        }

        for(int k = 0; k < 26; k++)
        {
            for(int i = 0; i < 26; i++)
            {
                if(dist[i][k] == inf)
                {
                    continue;
                }
                for(int j = 0; j < 26; j++)
                {
                    if(dist[k][j] < inf && dist[i][k] + dist[k][j] < dist[i][j])
                    {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        long ans = 0L;
        int n = s.length();
        for(int i = 0; i < n; i++)
        {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            if(c1 == c2)
            {
                continue;
            }

            int u = c1 - 'a';
            int v = c2 - 'a';
            long bestPos = inf;

            for(int c = 0; c < 26; c++)
            {
                if(dist[u][c] < inf && dist[v][c] < inf)
                {
                    long total = dist[u][c] + dist[v][c];
                    if(total < bestPos)
                    {
                        bestPos = total;
                    }
                }
            }

            if(bestPos >= inf)
            {
                return -1;
            }
            ans += bestPos;
        }
        return (int) ans;
    }
}