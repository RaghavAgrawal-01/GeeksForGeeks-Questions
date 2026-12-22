class Solution
{
    public int dominantPairs(int[] arr)
    {
        int n = arr.length;
        int half = n / 2;

        int[] right = new int[half];
        for(int j = 0; j < half; j++)
        {
            right[j] = arr[half + j];
        }
        Arrays.sort(right);

        int ans = 0;
        for(int i = 0; i < half; i++)
        {
            int limit = Math.floorDiv(arr[i], 5);
            int lo = 0;
            int hi = half;
            while(lo < hi)
            {
                int mid = lo + (hi - lo) / 2;
                if(right[mid] <= limit)
                {
                    lo = mid + 1;
                }
                else
                {
                    hi = mid;
                }
            }
            ans += lo;
        }
        return ans;
    }
}