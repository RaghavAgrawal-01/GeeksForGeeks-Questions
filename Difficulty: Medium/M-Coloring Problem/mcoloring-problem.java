class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] color = new int[n];
        return solve(0, n, adj, m, color);
    }

    private boolean solve(int v, int n, ArrayList<ArrayList<Integer>> adj, int m, int[] color) {
        if(v == n) {
            return true;
        }
        for(int c = 1; c <= m; c++) {
            if(isSafe(v, c, adj, color)) {
                color[v] = c;
                if(solve(v + 1, n, adj, m, color)) {
                    return true;
                }
                color[v] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int v, int c, ArrayList<ArrayList<Integer>> adj, int[] color) {
        for(int nxt : adj.get(v)) {
            if(color[nxt] == c) {
                return false;
            }
        }
        return true;
    }
}