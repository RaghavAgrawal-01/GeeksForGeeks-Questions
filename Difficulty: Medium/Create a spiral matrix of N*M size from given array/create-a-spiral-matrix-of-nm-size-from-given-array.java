class Solution {
    public int[][] spiralFill(int n, int m, int[] arr) {
        int[][] res = new int[n][m];
        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;
        int idx = 0;

        while(top <= bottom && left <= right) {
            for(int col = left; col <= right; col++) {
                res[top][col] = arr[idx++];
            }
            top++;

            for(int row = top; row <= bottom; row++) {
                res[row][right] = arr[idx++];
            }
            right--;

            if(top <= bottom) {
                for(int col = right; col >= left; col--) {
                    res[bottom][col] = arr[idx++];
                }
                bottom--;
            }

            if(left <= right) {
                for(int row = bottom; row >= top; row--) {
                    res[row][left] = arr[idx++];
                }
                left++;
            }
        }

        return res;
    }
}