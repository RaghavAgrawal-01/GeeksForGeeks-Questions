class Solution{
    public int reachableRooms(int n, int[][] gates){
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n + 1);
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(n + 1);
        for(int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for(int[] g : gates)
        {
            int u = g[0];
            int v = g[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }

        boolean[] visited = new boolean[n + 1];
        int[] order = new int[n];
        int orderIdx = 0;

        for(int i = 1; i <= n; i++)
        {
            if(!visited[i])
            {
                orderIdx = dfsOrder(i, adj, visited, order, orderIdx);
            }
        }

        int[] comp = new int[n + 1];
        Arrays.fill(comp, -1);
        int[] compSize = new int[n + 1];
        int cid = 0;

        for(int idx = n - 1; idx >= 0; idx--)
        {
            int start = order[idx];
            if(comp[start] != -1)
            {
                continue;
            }

            int size = 0;
            ArrayDeque<Integer> stack = new ArrayDeque<>();
            comp[start] = cid;
            stack.push(start);

            while(!stack.isEmpty())
            {
                int u = stack.pop();
                size++;
                for(int v : revAdj.get(u))
                {
                    if(comp[v] == -1)
                    {
                        comp[v] = cid;
                        stack.push(v);
                    }
                }
            }

            compSize[cid] = size;
            cid++;
        }

        boolean[] hasOutEdge = new boolean[cid];
        for(int u = 1; u <= n; u++)
        {
            int cu = comp[u];
            for(int v : adj.get(u))
            {
                int cv = comp[v];
                if(cu != cv)
                {
                    hasOutEdge[cu] = true;
                }
            }
        }

        int sinkCount = 0;
        int sinkComp = -1;
        for(int c = 0; c < cid; c++)
        {
            if(!hasOutEdge[c])
            {
                sinkCount++;
                sinkComp = c;
            }
        }

        if(sinkCount == 1)
        {
            return compSize[sinkComp];
        }
        return 0;
    }

    private int dfsOrder(int start, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int[] order, int orderIdx)
    {
        int n = adj.size() - 1;
        int[] uStack = new int[n + 1];
        int[] edgeIdx = new int[n + 1];
        int top = 0;

        visited[start] = true;
        uStack[top] = start;
        edgeIdx[top] = 0;

        while(top >= 0)
        {
            int u = uStack[top];
            ArrayList<Integer> neighbors = adj.get(u);
            if(edgeIdx[top] < neighbors.size())
            {
                int v = neighbors.get(edgeIdx[top]++);
                if(!visited[v])
                {
                    visited[v] = true;
                    top++;
                    uStack[top] = v;
                    edgeIdx[top] = 0;
                }
            }
            else
            {
                order[orderIdx++] = u;
                top--;
            }
        }

        return orderIdx;
    }
}