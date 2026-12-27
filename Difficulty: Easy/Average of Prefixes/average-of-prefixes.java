class Solution
{
    public int[] prefixAvg(int[] arr)
    {
        int n = arr.length;
        int[] ans = new int[n];
        long sum = 0;

        for(int i = 0; i < n; i++)
        {
            sum += arr[i];
            ans[i] = (int) (sum / (i + 1));
        }
        return ans;
    }
}