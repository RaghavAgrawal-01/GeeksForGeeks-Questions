class Solution
{
    public int minDiff(int k, int[] arr)
    {
        int n = arr.length;
        if(n - k <= 1)
        {
            return 0;
        }

        int[] prefMin = new int[n];
        int[] prefMax = new int[n];
        prefMin[0] = arr[0];
        prefMax[0] = arr[0];
        for(int i = 1; i < n; i++)
        {
            prefMin[i] = Math.min(prefMin[i - 1], arr[i]);
            prefMax[i] = Math.max(prefMax[i - 1], arr[i]);
        }

        int[] sufMin = new int[n];
        int[] sufMax = new int[n];
        sufMin[n - 1] = arr[n - 1];
        sufMax[n - 1] = arr[n - 1];
        for(int i = n - 2; i >= 0; i--)
        {
            sufMin[i] = Math.min(sufMin[i + 1], arr[i]);
            sufMax[i] = Math.max(sufMax[i + 1], arr[i]);
        }

        long ans = Long.MAX_VALUE;
        for(int i = 0; i <= n - k; i++)
        {
            int curMin = Integer.MAX_VALUE;
            int curMax = Integer.MIN_VALUE;

            if(i > 0)
            {
                curMin = Math.min(curMin, prefMin[i - 1]);
                curMax = Math.max(curMax, prefMax[i - 1]);
            }
            if(i + k < n)
            {
                curMin = Math.min(curMin, sufMin[i + k]);
                curMax = Math.max(curMax, sufMax[i + k]);
            }

            if(curMin <= curMax)
            {
                long diff = (long) curMax - curMin;
                if(diff < ans)
                {
                    ans = diff;
                }
            }
        }

        return (int) ans;
    }
}