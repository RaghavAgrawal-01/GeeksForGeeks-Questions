class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();
        if(v == 1)
        {
            ans.add(0);
            return ans;
        }
        int[] deg = new int[v];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < v; i++)
        {
            deg[i] = adj.get(i).size();
            if(deg[i] == 1)
            {
                q.offer(i);
            }
        }
        int rem = v;
        while(rem > 2)
        {
            int sz = q.size();
            rem -= sz;
            for(int k = 0; k < sz; k++)
            {
                int u = q.poll();
                for(int nxt : adj.get(u))
                {
                    deg[nxt]--;
                    if(deg[nxt] == 1)
                    {
                        q.offer(nxt);
                    }
                }
            }
        }
        while(!q.isEmpty()){
            ans.add(q.poll());
        }
        return ans;
    }
}