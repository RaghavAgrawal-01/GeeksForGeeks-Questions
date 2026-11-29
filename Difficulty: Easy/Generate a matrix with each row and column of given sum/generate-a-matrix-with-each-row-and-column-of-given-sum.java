class Solution {
    public int[][] generateMatrix(int[] rowSum, int[] colSum) {
        int n = rowSum.length;
        int m = colSum.length;
        int[][] mat = new int[n][m];
        int[] r = rowSum.clone();
        int[] c = colSum.clone();
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < m; j++)
            {
                int val = Math.min(r[i], c[j]);
                mat[i][j] = val;
                r[i] -= val;
                c[j] -= val;
            }
        }
        return mat;
    }
}