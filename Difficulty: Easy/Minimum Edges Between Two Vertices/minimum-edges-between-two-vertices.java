class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if(u == v) {
            return 0;
        }
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new LinkedList<>();
        dist[u] = 0;
        q.offer(u);
        while(!q.isEmpty()) {
            int curr = q.poll();
            for(int nxt : adj.get(curr)) {
                if(dist[nxt] == -1) {
                    dist[nxt] = dist[curr] + 1;
                    if(nxt == v) {
                        return dist[nxt];
                    }
                    q.offer(nxt);
                }
            }
        }
        return -1;
    }
}