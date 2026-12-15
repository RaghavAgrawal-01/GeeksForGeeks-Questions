class Solution{
    public ArrayList<ArrayList<Integer>> transitiveClosure(int[][] adj){
        int n = adj.length;
        boolean[][] reach = new boolean[n][n];

        for(int i = 0; i < n; i++)
        {
            reach[i][i] = true;
            for(int j = 0; j < n; j++)
            {
                if(adj[i][j] != 0)
                {
                    reach[i][j] = true;
                }
            }
        }

        for(int k = 0; k < n; k++)
        {
            for(int i = 0; i < n; i++)
            {
                if(!reach[i][k])
                {
                    continue;
                }
                for(int j = 0; j < n; j++)
                {
                    if(reach[k][j])
                    {
                        reach[i][j] = true;
                    }
                }
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(n);
        for(int i = 0; i < n; i++)
        {
            ArrayList<Integer> row = new ArrayList<>(n);
            for(int j = 0; j < n; j++)
            {
                row.add(reach[i][j] ? 1 : 0);
            }
            ans.add(row);
        }

        return ans;
    }
}