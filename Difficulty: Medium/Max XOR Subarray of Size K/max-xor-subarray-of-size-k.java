class Solution
{
    public int maxSubarrayXOR(int[] arr, int k)
    {
        int cur = 0;
        for(int i = 0; i < k; i++)
        {
            cur ^= arr[i];
        }

        int best = cur;
        for(int i = k; i < arr.length; i++)
        {
            cur ^= arr[i - k];
            cur ^= arr[i];
            if(cur > best)
            {
                best = cur;
            }
        }
        return best;
    }
}