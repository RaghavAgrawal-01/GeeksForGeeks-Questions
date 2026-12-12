class Solution
{
    public int countSpanTree(int V, int[][] edges)
    {
        if(V <= 1)
        {
            return 1;
        }

        int n = V - 1;
        long[][] a = new long[n][n];

        for(int[] e : edges)
        {
            int u = e[0];
            int v = e[1];
            if(u == v)
            {
                continue;
            }
            if(u < n)
            {
                a[u][u]++;
            }
            if(v < n)
            {
                a[v][v]++;
            }
            if(u < n && v < n)
            {
                a[u][v]--;
                a[v][u]--;
            }
        }

        long sign = 1L;
        long prevPivot = 1L;

        for(int k = 0; k < n - 1; k++)
        {
            if(a[k][k] == 0L)
            {
                int swapRow = -1;
                for(int r = k + 1; r < n; r++)
                {
                    if(a[r][k] != 0L)
                    {
                        swapRow = r;
                        break;
                    }
                }
                if(swapRow == -1)
                {
                    return 0;
                }
                long[] tmp = a[k];
                a[k] = a[swapRow];
                a[swapRow] = tmp;
                sign = -sign;
            }

            long pivot = a[k][k];
            for(int i = k + 1; i < n; i++)
            {
                for(int j = k + 1; j < n; j++)
                {
                    long num = a[i][j] * pivot - a[i][k] * a[k][j];
                    a[i][j] = num / prevPivot;
                }
            }
            prevPivot = pivot;
        }

        long det = sign * a[n - 1][n - 1];
        return (int) det;
    }
}