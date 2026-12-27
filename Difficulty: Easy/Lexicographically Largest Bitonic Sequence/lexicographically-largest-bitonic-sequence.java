class Solution
{
    public int[] bitonicArray(int n, int l, int r)
    {
        long rangeLen = (long) r - l + 1;
        long maxLen = 2 * rangeLen - 1;
        if(n > maxLen)
        {
            return new int[]{-1};
        }

        int maxDrop = (int) Math.min(n - 1L, (long) r - l);
        int peak = Math.max(1, n - 1 - maxDrop);

        int[] ans = new int[n];
        ans[peak] = r;

        for(int i = 0; i < peak; i++)
        {
            ans[i] = r - (peak - i);
        }
        for(int i = peak + 1; i < n; i++)
        {
            ans[i] = r - (i - peak);
        }

        return ans;
    }
}