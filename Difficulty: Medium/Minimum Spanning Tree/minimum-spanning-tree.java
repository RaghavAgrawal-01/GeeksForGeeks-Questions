class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, 0});
        int totalWeight = 0;
        int edgesUsed = 0;
        while(!pq.isEmpty() && edgesUsed < n)
        {
            int[] curr = pq.poll();
            int w = curr[0];
            int u = curr[1];
            if(visited[u]) {
                continue;
            }
            visited[u] = true;
            totalWeight += w;
            edgesUsed++;

            for(ArrayList<Integer> edge : adj.get(u))
            {
                int v = edge.get(0);
                int edgeW = edge.get(1);
                if(!visited[v]) {
                    pq.offer(new int[]{edgeW, v});
                }
            }
        }
        return totalWeight;
    }
}