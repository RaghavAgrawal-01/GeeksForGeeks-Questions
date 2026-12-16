class Solution{
    public int cntOnes(int[][] grid){
        if(grid == null || grid.length == 0 || grid[0].length == 0)
        {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                boolean isBorder = (r == 0 || r == rows - 1 || c == 0 || c == cols - 1);
                if(isBorder && grid[r][c] == 1 && !visited[r][c])
                {
                    visited[r][c] = true;
                    q.offer(r * cols + c);
                }
            }
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while(!q.isEmpty())
        {
            int cell = q.poll();
            int r = cell / cols;
            int c = cell % cols;

            for(int d = 0; d < 4; d++)
            {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if(nr >= 0 && nr < rows && nc >= 0 && nc < cols)
                {
                    if(grid[nr][nc] == 1 && !visited[nr][nc])
                    {
                        visited[nr][nc] = true;
                        q.offer(nr * cols + nc);
                    }
                }
            }
        }
        int trapped = 0;
        for(int r = 1; r < rows - 1; r++)
        {
            for(int c = 1; c < cols - 1; c++)
            {
                if(grid[r][c] == 1 && !visited[r][c])
                {
                    trapped++;
                }
            }
        }
        return trapped;
    }
}