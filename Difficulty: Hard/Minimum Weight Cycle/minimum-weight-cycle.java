class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int inf = (int) 1e9;
        int ans = inf;

        for(int u = 0; u < n; u++) {
            for(ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if(u >= v) {
                    continue;
                }

                int[] dist = new int[n];
                Arrays.fill(dist, inf);
                dist[u] = 0;

                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
                pq.offer(new int[]{0, u});

                while(!pq.isEmpty()) {
                    int[] cur = pq.poll();
                    int d = cur[0];
                    int x = cur[1];

                    if(d > dist[x]) {
                        continue;
                    }
                    if(x == v) {
                        break;
                    }

                    for(ArrayList<Integer> nxtEdge : adj.get(x)) {
                        int nxt = nxtEdge.get(0);
                        int wt = nxtEdge.get(1);

                        boolean isSkippedDirectEdge =
                            (x == u && nxt == v && wt == w) ||
                            (x == v && nxt == u && wt == w);
                        if(isSkippedDirectEdge) {
                            continue;
                        }

                        if(d + wt < dist[nxt]) {
                            dist[nxt] = d + wt;
                            pq.offer(new int[]{dist[nxt], nxt});
                        }
                    }
                }

                if(dist[v] < inf) {
                    ans = Math.min(ans, dist[v] + w);
                }
            }
        }

        return ans == inf ? -1 : ans;
    }
}