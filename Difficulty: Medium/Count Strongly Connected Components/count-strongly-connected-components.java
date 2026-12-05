class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < n; i++) {
            if(!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            revAdj.add(new ArrayList<>());
        }
        for(int u = 0; u < n; u++) {
            for(int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        Arrays.fill(visited, false);
        int sccCount = 0;

        while(!stack.isEmpty()) {
            int node = stack.pop();
            if(!visited[node]) {
                dfs2(node, revAdj, visited);
                sccCount++;
            }
        }

        return sccCount;
    }

    private void dfs1(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for(int v : adj.get(u)) {
            if(!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private void dfs2(int u, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        visited[u] = true;
        for(int v : revAdj.get(u)) {
            if(!visited[v]) {
                dfs2(v, revAdj, visited);
            }
        }
    }
}