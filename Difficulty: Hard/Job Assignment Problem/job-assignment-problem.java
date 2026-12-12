class Solution
{
    int assignmentProb(int[][] mat)
    {
        int n = mat.length;
        long inf = Long.MAX_VALUE / 4;

        long[] u = new long[n + 1];
        long[] v = new long[n + 1];
        int[] p = new int[n + 1];
        int[] way = new int[n + 1];

        for(int i = 1; i <= n; i++)
        {
            p[0] = i;
            int j0 = 0;
            long[] minv = new long[n + 1];
            boolean[] used = new boolean[n + 1];
            Arrays.fill(minv, inf);

            while(true)
            {
                used[j0] = true;
                int i0 = p[j0];
                long delta = inf;
                int j1 = 0;

                for(int j = 1; j <= n; j++)
                {
                    if(!used[j])
                    {
                        long cur = (long) mat[i0 - 1][j - 1] - u[i0] - v[j];
                        if(cur < minv[j])
                        {
                            minv[j] = cur;
                            way[j] = j0;
                        }
                        if(minv[j] < delta)
                        {
                            delta = minv[j];
                            j1 = j;
                        }
                    }
                }

                for(int j = 0; j <= n; j++)
                {
                    if(used[j])
                    {
                        u[p[j]] += delta;
                        v[j] -= delta;
                    }
                    else
                    {
                        minv[j] -= delta;
                    }
                }

                j0 = j1;
                if(p[j0] == 0)
                {
                    break;
                }
            }

            while(true)
            {
                int j1 = way[j0];
                p[j0] = p[j1];
                j0 = j1;
                if(j0 == 0)
                {
                    break;
                }
            }
        }

        long ans = 0L;
        for(int j = 1; j <= n; j++)
        {
            if(p[j] > 0)
            {
                ans += mat[p[j] - 1][j - 1];
            }
        }
        return (int) ans;
    }
}