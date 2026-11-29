class Solution {
    private static final int MOD = 1000000007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return dfs(u, v, adj, dp);
    }

    private int dfs(int curr, int target, ArrayList<ArrayList<Integer>> adj, int[] dp) {
        if(curr == target) {
            return 1;
        }
        if(dp[curr] != -1) {
            return dp[curr];
        }
        long total = 0;
        for(int nxt : adj.get(curr)) {
            total = (total + dfs(nxt, target, adj, dp)) % MOD;
        }
        dp[curr] = (int)total;
        return dp[curr];
    }
}