class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for(int start = 0; start < n; start++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            ArrayDeque<Integer> q = new ArrayDeque<>();
            dist[start] = 0;
            q.offer(start);

            while(!q.isEmpty()) {
                int u = q.poll();
                if(dist[u] * 2 >= ans) {
                    continue;
                }

                for(int v : adj.get(u)) {
                    if(dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        q.offer(v);
                    }
                    else if(v != parent[u]) {
                        int cycleLen = dist[u] + dist[v] + 1;
                        if(cycleLen < ans) {
                            ans = cycleLen;
                        }
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}