class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] state = new int[n];
        for(int i = 0; i < n; i++) {
            if(state[i] == 0) {
                if(dfs(i, adj, state)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] state) {
        state[u] = 1;
        for(int v : adj.get(u)) {
            if(state[v] == 1) {
                return true;
            }
            if(state[v] == 0) {
                if(dfs(v, adj, state)) {
                    return true;
                }
            }
        }
        state[u] = 2;
        return false;
    }
}