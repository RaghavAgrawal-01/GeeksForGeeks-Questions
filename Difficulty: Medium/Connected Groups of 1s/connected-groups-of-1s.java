class Solution{
    public int countGroups(int[][] grid){
        if(grid == null || grid.length == 0 || grid[0].length == 0)
        {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int groups = 0;
        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                if(grid[r][c] == 1 && !visited[r][c])
                {
                    groups++;
                    visited[r][c] = true;
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    q.offer(r * cols + c);
                    while(!q.isEmpty())
                    {
                        int cell = q.poll();
                        int cr = cell / cols;
                        int cc = cell % cols;
                        for(int d = 0; d < 4; d++)
                        {
                            int nr = cr + dr[d];
                            int nc = cc + dc[d];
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
                }
            }
        }

        return groups;
    }
}