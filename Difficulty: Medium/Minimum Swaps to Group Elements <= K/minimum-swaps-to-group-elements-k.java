class Solution
{
    int minSwap(int[] arr, int k)
    {
        int n = arr.length;
        int good = 0;

        for(int x : arr)
        {
            if(x <= k)
            {
                good++;
            }
        }

        if(good <= 1)
        {
            return 0;
        }

        int bad = 0;
        for(int i = 0; i < good; i++)
        {
            if(arr[i] > k)
            {
                bad++;
            }
        }

        int ans = bad;
        for(int i = good; i < n; i++)
        {
            if(arr[i - good] > k)
            {
                bad--;
            }
            if(arr[i] > k)
            {
                bad++;
            }
            if(bad < ans)
            {
                ans = bad;
            }
        }

        return ans;
    }
}