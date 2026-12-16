class Solution{
    public ArrayList<Integer> findOrder(int n, int[][] pre){
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n);
        for(int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for(int[] p : pre)
        {
            int task = p[0];
            int prereq = p[1];
            adj.get(prereq).add(task);
            inDegree[task]++;
        }

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < n; i++)
        {
            if(inDegree[i] == 0)
            {
                q.offer(i);
            }
        }

        ArrayList<Integer> order = new ArrayList<>(n);
        while(!q.isEmpty())
        {
            int cur = q.poll();
            order.add(cur);
            for(int next : adj.get(cur))
            {
                inDegree[next]--;
                if(inDegree[next] == 0)
                {
                    q.offer(next);
                }
            }
        }

        if(order.size() != n)
        {
            return new ArrayList<>();
        }
        return order;
    }
}