class Solution {
    int reachableRooms(int n, int gates[][]) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n + 1);
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>(n + 1);
        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }
        for(int[] g : gates) {
            int u = g[0];
            int v = g[1];
            adj.get(u).add(v);
            rev.get(v).add(u);
        }
        boolean[] visited = new boolean[n + 1];
        int[] order = new int[n];
        int orderIdx = 0;
        for(int start = 1; start <= n; start++)
        {
            if(visited[start]) {
                continue;
            }
            visited[start] = true;
            Deque<int[]> st = new ArrayDeque<>();
            st.push(new int[]{start, 0});
            while(!st.isEmpty())
            {
                int[] cur = st.peek();
                int u = cur[0];
                int idx = cur[1];
                ArrayList<Integer> nbrs = adj.get(u);
                if(idx < nbrs.size()) {
                    cur[1] = idx + 1;
                    int nxt = nbrs.get(idx);
                    if(!visited[nxt]) {
                        visited[nxt] = true;
                        st.push(new int[]{nxt, 0});
                    }
                }
                else {
                    order[orderIdx++] = u;
                    st.pop();
                }
            }
        }
        int[] comp = new int[n + 1];
        Arrays.fill(comp, -1);
        ArrayList<Integer> compSize = new ArrayList<>();
        int compId = 0;
        for(int i = orderIdx - 1; i >= 0; i--)
        {
            int start = order[i];
            if(comp[start] != -1) {
                continue;
            }
            comp[start] = compId;
            int size = 0;
            Deque<Integer> q = new ArrayDeque<>();
            q.offer(start);
            while(!q.isEmpty())
            {
                int u = q.poll();
                size++;
                for(int prev : rev.get(u))
                {
                    if(comp[prev] == -1) {
                        comp[prev] = compId;
                        q.offer(prev);
                    }
                }
            }
            compSize.add(size);
            compId++;
        }
        int[] condOut = new int[compId];
        for(int u = 1; u <= n; u++)
        {
            int cu = comp[u];
            for(int v : adj.get(u)) {
                int cv = comp[v];
                if(cu != cv) {
                    condOut[cu]++;
                }
            }
        }
        int sinkComp = -1;
        int sinkCount = 0;
        for(int c = 0; c < compId; c++)
        {
            if(condOut[c] == 0) {
                sinkComp = c;
                sinkCount++;
            }
        }
        return sinkCount == 1 ? compSize.get(sinkComp) : 0;
    }
}