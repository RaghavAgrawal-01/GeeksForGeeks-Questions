class Solution
{
    public int longestCycle(ArrayList<ArrayList<Integer>> adj)
    {
        int n = adj.size();
        int[] nxt = new int[n];
        for(int i = 0; i < n; i++)
        {
            nxt[i] = adj.get(i).isEmpty() ? -1 : adj.get(i).get(0);
        }
        int[] visitedStep = new int[n];
        ArrayList<Integer> path = new ArrayList<>();
        int ans = -1;
        for(int start = 0; start < n; start++)
        {
            if(visitedStep[start] != 0)
            {
                continue;
            }
            path.clear();
            int cur = start;
            int step = 0;
            while(cur != -1)
            {
                if(visitedStep[cur] != 0)
                {
                    if(visitedStep[cur] > 0)
                    {
                        int cycleLen = step - visitedStep[cur] + 1;
                        if(cycleLen > ans)
                        {
                            ans = cycleLen;
                        }
                    }
                    break;
                }
                step++;
                visitedStep[cur] = step;
                path.add(cur);
                cur = nxt[cur];
            }
            for(int node : path)
            {
                visitedStep[node] = -1;
            }
        }
        return ans;
    }
}