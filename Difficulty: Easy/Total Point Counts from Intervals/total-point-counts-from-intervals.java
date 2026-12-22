class Solution
{
    public int[] pointCounts(int n, int[][] intervals)
    {
        int[] diff = new int[n + 1];

        for(int[] iv : intervals)
        {
            int l = iv[0];
            int r = iv[1];
            int count = iv[2];

            diff[l] += count;
            if(r + 1 < n)
            {
                diff[r + 1] -= count;
            }
        }

        int[] ans = new int[n];
        int cur = 0;
        for(int i = 0; i < n; i++)
        {
            cur += diff[i];
            ans[i] = cur;
        }

        return ans;
    }
}