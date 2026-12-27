class Solution
{
    public int maxSubarraySum(int[] arr, int k)
    {
        long windowSum = 0;
        for(int i = 0; i < k; i++)
        {
            windowSum += arr[i];
        }

        long best = windowSum;
        for(int i = k; i < arr.length; i++)
        {
            windowSum += arr[i] - arr[i - k];
            if(windowSum > best)
            {
                best = windowSum;
            }
        }

        return (int) best;
    }
}