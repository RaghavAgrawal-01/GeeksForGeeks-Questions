class Solution{
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x){
        int vCount = adj.size();
        if(x < 0 || x >= vCount)
        {
            return -1;
        }
        if(x == 0)
        {
            return 0;
        }

        boolean[] visited = new boolean[vCount];
        int[] level = new int[vCount];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        visited[0] = true;
        level[0] = 0;
        q.offer(0);

        while(!q.isEmpty())
        {
            int u = q.poll();
            int nextLevel = level[u] + 1;

            for(int v : adj.get(u))
            {
                if(!visited[v])
                {
                    visited[v] = true;
                    level[v] = nextLevel;
                    if(v == x)
                    {
                        return level[v];
                    }
                    q.offer(v);
                }
            }
        }

        return -1;
    }
}