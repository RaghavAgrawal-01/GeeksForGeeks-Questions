class Solution{
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest){
        int n = adj.size();
        long[] distToDest = new long[n + 1];
        Arrays.fill(distToDest, Long.MAX_VALUE);
        distToDest[dest] = 0L;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0L, dest});
        while(!pq.isEmpty()){
            long[] curState = pq.poll();
            long d = curState[0];
            int u = (int) curState[1];
            if(d > distToDest[u]){
                continue;
            }
            if(u - 1 < 0 || u - 1 >= n){
                continue;
            }
            for(ArrayList<Integer> edge : adj.get(u - 1)){
                int v = edge.get(0);
                long w = edge.get(1);
                long nd = d + w;
                if(nd < distToDest[v]){
                    distToDest[v] = nd;
                    pq.offer(new long[]{nd, v});
                }
            }
        }
        ArrayList<Integer> path = new ArrayList<>();
        if(distToDest[src] == Long.MAX_VALUE){
            path.add(-1);
            return path;
        }
        int cur = src;
        long rem = distToDest[src];
        path.add(cur);
        while(cur != dest)
        {
            int bestV = -1;
            long bestRem = Long.MAX_VALUE;

            for(ArrayList<Integer> edge : adj.get(cur - 1))
            {
                int v = edge.get(0);
                long w = edge.get(1);
                if(distToDest[v] != Long.MAX_VALUE && w + distToDest[v] == rem)
                {
                    if(bestV == -1 || v < bestV){
                        bestV = v;
                        bestRem = distToDest[v];
                    }
                }
            }
            if(bestV == -1){
                ArrayList<Integer> unreachable = new ArrayList<>();
                unreachable.add(-1);
                return unreachable;
            }
            path.add(bestV);
            cur = bestV;
            rem = bestRem;
        }
        return path;
    }
}