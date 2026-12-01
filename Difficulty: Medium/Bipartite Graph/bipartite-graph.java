class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for(int start = 0; start < n; start++) {
            if(color[start] == -1) {
                Queue<Integer> q = new LinkedList<>();
                color[start] = 0;
                q.offer(start);

                while(!q.isEmpty()) {
                    int u = q.poll();
                    for(int v : adj.get(u)) {
                        if(color[v] == -1) {
                            color[v] = 1 - color[u];
                            q.offer(v);
                        }
                        else if(color[v] == color[u]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}