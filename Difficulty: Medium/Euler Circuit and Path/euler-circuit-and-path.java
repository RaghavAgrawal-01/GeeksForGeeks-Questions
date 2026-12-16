class Solution{
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj){
        int vCount = adj.size();
        int start = -1;
        int oddCount = 0;
        for(int i = 0; i < vCount; i++)
        {
            int deg = adj.get(i).size();
            if(deg > 0 && start == -1)
            {
                start = i;
            }
            if((deg & 1) != 0)
            {
                oddCount++;
            }
        }
        if(start == -1)
        {
            return 2;
        }
        boolean[] visited = new boolean[vCount];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        visited[start] = true;
        stack.push(start);
        while(!stack.isEmpty())
        {
            int u = stack.pop();
            for(int v : adj.get(u))
            {
                if(!visited[v])
                {
                    visited[v] = true;
                    stack.push(v);
                }
            }
        }
        for(int i = 0; i < vCount; i++)
        {
            if(!adj.get(i).isEmpty() && !visited[i])
            {
                return 0;
            }
        }
        if(oddCount == 0){
            return 2;
        }
        if(oddCount == 2)
        {
            return 1;
        }
        return 0;
    }
}