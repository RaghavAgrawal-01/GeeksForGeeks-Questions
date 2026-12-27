class Solution
{
    public ArrayList<Integer> findMean(int[] arr, int[][] queries)
    {
        int n = arr.length;
        long[] pref = new long[n + 1];
        for(int i = 0; i < n; i++)
        {
            pref[i + 1] = pref[i] + arr[i];
        }

        ArrayList<Integer> ans = new ArrayList<>(queries.length);
        for(int i = 0; i < queries.length; i++)
        {
            int l = queries[i][0];
            int r = queries[i][1];
            long sum = pref[r + 1] - pref[l];
            int count = r - l + 1;
            ans.add((int) (sum / count));
        }
        return ans;
    }
}