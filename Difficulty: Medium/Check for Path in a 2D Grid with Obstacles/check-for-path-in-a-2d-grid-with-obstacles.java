class Solution{
    public boolean isPathPossible(int[][] mat){
        int n = mat.length;
        int sr = -1;
        int sc = -1;
        for(int r = 0; r < n; r++)
        {
            for(int c = 0; c < n; c++)
            {
                if(mat[r][c] == 1)
                {
                    sr = r;
                    sc = c;
                    break;
                }
            }
            if(sr != -1)
            {
                break;
            }
        }
        if(sr == -1)
        {
            return false;
        }
        boolean[][] visited = new boolean[n][n];
        visited[sr][sc] = true;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(sr * n + sc);
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while(!q.isEmpty())
        {
            int cell = q.poll();
            int r = cell / n;
            int c = cell % n;

            for(int d = 0; d < 4; d++)
            {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if(nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc])
                {
                    int val = mat[nr][nc];
                    if(val == 2)
                    {
                        return true;
                    }
                    if(val == 3)
                    {
                        visited[nr][nc] = true;
                        q.offer(nr * n + nc);
                    }
                }
            }
        }
        return false;
    }
}