class Solution{
    public int minCostPath(int[][] mat){
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] dist = new int[rows][cols];
        for(int r = 0; r < rows; r++)
        {
            Arrays.fill(dist[r], Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[]{0, 0, 0});
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int r = cur[0];
            int c = cur[1];
            int eff = cur[2];

            if(eff > dist[r][c])
            {
                continue;
            }
            if(r == rows - 1 && c == cols - 1)
            {
                return eff;
            }
            int curVal = mat[r][c];
            for(int d = 0; d < 4; d++)
            {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if(nr >= 0 && nr < rows && nc >= 0 && nc < cols)
                {
                    int stepDiff = Math.abs(curVal - mat[nr][nc]);
                    int nextEff = Math.max(eff, stepDiff);
                    if(nextEff < dist[nr][nc])
                    {
                        dist[nr][nc] = nextEff;
                        pq.offer(new int[]{nr, nc, nextEff});
                    }
                }
            }
        }
        return dist[rows - 1][cols - 1];
    }
}