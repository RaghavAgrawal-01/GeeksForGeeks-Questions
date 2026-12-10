class Solution {
    public int maxCities(int[] loc, int[][] roads, int k) {
        int n = loc.length;
        long limit = k;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(n + 1);
        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] r : roads) {
            int u = r[0];
            int v = r[1];
            long dist = Math.abs((long) loc[u - 1] - (long) loc[v - 1]);
            if(dist <= limit) {
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }

        boolean[] visited = new boolean[n + 1];
        int ans = 1;

        for(int start = 1; start <= n; start++) {
            if(visited[start]) {
                continue;
            }

            ArrayList<Integer> comp = new ArrayList<>();
            ArrayDeque<Integer> q1 = new ArrayDeque<>();
            visited[start] = true;
            q1.offer(start);

            int farthest = start;
            int maxD1 = 0;

            ArrayList<Integer> touched1 = new ArrayList<>();
            HashMap<Integer, Integer> d1 = new HashMap<>();
            d1.put(start, 0);
            touched1.add(start);

            while(!q1.isEmpty()) {
                int u = q1.poll();
                comp.add(u);
                int du = d1.get(u);
                if(du > maxD1) {
                    maxD1 = du;
                    farthest = u;
                }
                for(int v : adj.get(u)) {
                    if(!visited[v]) {
                        visited[v] = true;
                        d1.put(v, du + 1);
                        touched1.add(v);
                        q1.offer(v);
                    }
                }
            }

            HashMap<Integer, Integer> d2 = new HashMap<>();
            ArrayDeque<Integer> q2 = new ArrayDeque<>();
            d2.put(farthest, 0);
            q2.offer(farthest);
            int maxEdges = 0;

            while(!q2.isEmpty()) {
                int u = q2.poll();
                int du = d2.get(u);
                if(du > maxEdges) {
                    maxEdges = du;
                }
                for(int v : adj.get(u)) {
                    if(!d2.containsKey(v)) {
                        d2.put(v, du + 1);
                        q2.offer(v);
                    }
                }
            }

            ans = Math.max(ans, maxEdges + 1);
        }

        return ans;
    }
}