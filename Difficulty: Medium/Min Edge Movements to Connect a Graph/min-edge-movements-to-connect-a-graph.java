class Solution{
    public int minEdgesReq(int V, int[][] edges){
        if(V <= 1){
            return 0;
        }
        int[] parent = new int[V];
        int[] rank = new int[V];
        for(int i = 0; i < V; i++){
            parent[i] = i;
        }
        int components = V;
        int extraEdges = 0;
        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
            int ru = find(parent, u);
            int rv = find(parent, v);
            if(ru == rv){
                extraEdges++;
            }
            else{
                if(rank[ru] < rank[rv]){
                    parent[ru] = rv;
                }
                else if(rank[rv] < rank[ru]){
                    parent[rv] = ru;
                }
                else{
                    parent[rv] = ru;
                    rank[ru]++;
                }
                components--;
            }
        }
        int needed = components - 1;
        if(extraEdges >= needed){
            return needed;
        }
        return -1;
    }
    private int find(int[] parent, int x){
        while(parent[x] != x){
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}