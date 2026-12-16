class Solution{
    public int maxRemove(int[][] stones){
        if(stones == null || stones.length <= 1)
        {
            return 0;
        }

        int n = stones.length;
        int[] parent = new int[n];
        int[] rank = new int[n];
        for(int i = 0; i < n; i++)
        {
            parent[i] = i;
        }

        HashMap<Integer, Integer> rowOwner = new HashMap<>();
        HashMap<Integer, Integer> colOwner = new HashMap<>();

        for(int i = 0; i < n; i++)
        {
            int r = stones[i][0];
            int c = stones[i][1];

            if(rowOwner.containsKey(r))
            {
                union(parent, rank, rowOwner.get(r), i);
            }
            else
            {
                rowOwner.put(r, i);
            }

            if(colOwner.containsKey(c))
            {
                union(parent, rank, colOwner.get(c), i);
            }
            else
            {
                colOwner.put(c, i);
            }
        }

        int components = 0;
        for(int i = 0; i < n; i++)
        {
            if(find(parent, i) == i)
            {
                components++;
            }
        }

        return n - components;
    }

    private int find(int[] parent, int x)
    {
        while(parent[x] != x)
        {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] rank, int a, int b)
    {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if(ra == rb)
        {
            return;
        }
        if(rank[ra] < rank[rb])
        {
            parent[ra] = rb;
        }
        else if(rank[rb] < rank[ra])
        {
            parent[rb] = ra;
        }
        else
        {
            parent[rb] = ra;
            rank[ra]++;
        }
    }
}