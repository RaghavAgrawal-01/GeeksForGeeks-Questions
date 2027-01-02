class Solution
{
    public int countSubarrays(int[] arr, int l, int r)
    {
        return (int) (countAtMost(arr, r) - countAtMost(arr, (long) l - 1));
    }

    private long countAtMost(int[] arr, long bound)
    {
        if(bound < 0)
        {
            return 0;
        }

        long total = 0;
        long len = 0;

        for(int x : arr)
        {
            if(x <= bound)
            {
                len++;
                total += len;
            }
            else
            {
                len = 0;
            }
        }
        return total;
    }
}