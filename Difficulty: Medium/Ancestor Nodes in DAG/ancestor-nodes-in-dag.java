class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            revAdj.add(new ArrayList<>());
        }
        for(int u = 0; u < n; u++) {
            for(int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            ans.add(null);
        }

        for(int i = 0; i < n; i++) {
            dfs(i, revAdj, ans);
        }
        return ans;
    }

    private ArrayList<Integer> dfs(int node, ArrayList<ArrayList<Integer>> revAdj, ArrayList<ArrayList<Integer>> ans) {
        if(ans.get(node) != null) {
            return ans.get(node);
        }
        TreeSet<Integer> set = new TreeSet<>();
        for(int parent : revAdj.get(node)) {
            set.add(parent);
            set.addAll(dfs(parent, revAdj, ans));
        }
        ArrayList<Integer> res = new ArrayList<>(set);
        ans.set(node, res);
        return res;
    }
}