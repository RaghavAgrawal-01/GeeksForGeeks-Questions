class Solution
{
    public int secondMST(int V, int[][] edges)
    {
        if(V <= 1)
        {
            return -1;
        }

        int m = edges.length;
        int[][] sorted = new int[m][3];
        for(int i = 0; i < m; i++)
        {
            sorted[i][0] = edges[i][0];
            sorted[i][1] = edges[i][1];
            sorted[i][2] = edges[i][2];
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));

        DSU baseDsu = new DSU(V);
        long mstWeight = 0L;
        int mstEdges = 0;
        boolean[] inMst = new boolean[m];

        for(int i = 0; i < m; i++)
        {
            if(baseDsu.union(sorted[i][0], sorted[i][1]))
            {
                mstWeight += sorted[i][2];
                mstEdges++;
                inMst[i] = true;
            }
        }

        if(mstEdges != V - 1)
        {
            return -1;
        }

        long inf = Long.MAX_VALUE;
        long ans = inf;

        for(int skipIdx = 0; skipIdx < m; skipIdx++)
        {
            if(!inMst[skipIdx])
            {
                continue;
            }
            DSU dsu = new DSU(V);
            long curWeight = 0L;
            int used = 0;

            for(int i = 0; i < m; i++)
            {
                if(i == skipIdx)
                {
                    continue;
                }
                if(dsu.union(sorted[i][0], sorted[i][1]))
                {
                    curWeight += sorted[i][2];
                    used++;
                    if(used == V - 1)
                    {
                        break;
                    }
                }
            }

            if(used == V - 1 && curWeight > mstWeight && curWeight < ans)
            {
                ans = curWeight;
            }
        }

        for(int forceIdx = 0; forceIdx < m; forceIdx++)
        {
            if(inMst[forceIdx])
            {
                continue;
            }
            DSU dsu = new DSU(V);
            dsu.union(sorted[forceIdx][0], sorted[forceIdx][1]);
            long curWeight = sorted[forceIdx][2];
            int used = 1;

            for(int i = 0; i < m; i++)
            {
                if(i == forceIdx)
                {
                    continue;
                }
                if(dsu.union(sorted[i][0], sorted[i][1]))
                {
                    curWeight += sorted[i][2];
                    used++;
                    if(used == V - 1)
                    {
                        break;
                    }
                }
            }

            if(used == V - 1 && curWeight > mstWeight && curWeight < ans)
            {
                ans = curWeight;
            }
        }

        return ans == inf ? -1 : (int) ans;
    }

    private static class DSU
    {
        int[] parent;
        int[] rank;

        DSU(int n)
        {
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++)
            {
                parent[i] = i;
            }
        }

        int find(int x)
        {
            while(parent[x] != x)
            {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b)
        {
            int ra = find(a);
            int rb = find(b);
            if(ra == rb)
            {
                return false;
            }
            if(rank[ra] < rank[rb])
            {
                int tmp = ra;
                ra = rb;
                rb = tmp;
            }
            parent[rb] = ra;
            if(rank[ra] == rank[rb])
            {
                rank[ra]++;
            }
            return true;
        }
    }
}