class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];

        for(int start = 0; start < n; start++) {
            if(!visited[start]) {
                Queue<int[]> q = new LinkedList<>();
                visited[start] = true;
                q.offer(new int[]{start, -1});

                while(!q.isEmpty()) {
                    int[] curr = q.poll();
                    int node = curr[0];
                    int parent = curr[1];

                    for(int nxt : adj.get(node)) {
                        if(!visited[nxt]) {
                            visited[nxt] = true;
                            q.offer(new int[]{nxt, node});
                        }
                        else if(nxt != parent) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}