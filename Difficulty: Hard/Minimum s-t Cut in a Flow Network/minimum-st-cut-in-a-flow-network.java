class Solution {
    public ArrayList<ArrayList<Integer>> minimumCut(int[][] a, int s, int t) {
        int n = a.length;
        int[][] flow = new int[n][n];
        while(true)
        {
            int[] parent = new int[n];
            Arrays.fill(parent, -1);
            parent[s] = -2;
            int[] pushed = new int[n];
            pushed[s] = Integer.MAX_VALUE;
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.offer(s);
            while(!q.isEmpty())
            {
                int u = q.poll();
                if(u == t) {
                    break;
                }
                for(int v = 0; v < n; v++) {
                    int rem = a[u][v] - flow[u][v];
                    if(rem > 0 && parent[v] == -1) {
                        parent[v] = u;
                        pushed[v] = Math.min(pushed[u], rem);
                        q.offer(v);
                    }
                }
            }
            if(parent[t] == -1) {
                break;
            }
            int aug = pushed[t];
            int cur = t;
            while(cur != s) {
                int prev = parent[cur];
                flow[prev][cur] += aug;
                flow[cur][prev] -= aug;
                cur = prev;
            }
        }
        boolean[] inS = new boolean[n];
        inS[s] = true;
        ArrayDeque<Integer> reachQ = new ArrayDeque<>();
        reachQ.offer(s);
        while(!reachQ.isEmpty())
        {
            int u = reachQ.poll();
            for(int v = 0; v < n; v++)
            {
                if(!inS[v] && (a[u][v] - flow[u][v]) > 0) {
                    inS[v] = true;
                    reachQ.offer(v);
                }
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int u = 0; u < n; u++)
        {
            if(inS[u])
            {
                for(int v = 0; v < n; v++)
                {
                    if(!inS[v] && a[u][v] > 0) {
                        ArrayList<Integer> edge = new ArrayList<>(2);
                        edge.add(u);
                        edge.add(v);
                        ans.add(edge);
                    }
                }
            }
        }

        return ans;
    }
}