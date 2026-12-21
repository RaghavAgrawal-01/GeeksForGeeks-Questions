class Solution
{
    public ArrayList<Integer> decodeArray(int[] presum)
    {
        int n = presum.length;
        ArrayList<Integer> ans = new ArrayList<>(n);
        if(n == 0)
        {
            return ans;
        }

        ans.add(presum[0]);
        for(int i = 1; i < n; i++)
        {
            ans.add(presum[i] - presum[i - 1]);
        }
        return ans;
    }
}