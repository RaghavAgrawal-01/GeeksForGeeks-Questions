class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        if(n <= 1) {
            return 0;
        }
        int end1 = bfsFarthest(0, n, adj)[0];
        return bfsFarthest(end1, n, adj)[1];
    }
    private int[] bfsFarthest(int start, int n, ArrayList<ArrayList<Integer>> adj) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        dist[start] = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(start);
        int farthestNode = start;
        int maxDist = 0;
        while(!q.isEmpty())
        {
            int u = q.poll();
            int du = dist[u];
            if(du > maxDist) {
                maxDist = du;
                farthestNode = u;
            }
            for(int v : adj.get(u))
            {
                if(dist[v] == -1) {
                    dist[v] = du + 1;
                    q.offer(v);
                }
            }
        }
        return new int[]{farthestNode, maxDist};
    }
}