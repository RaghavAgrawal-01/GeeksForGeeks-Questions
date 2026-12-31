class Solution
{
    public int kBitFlips(int[] arr, int k)
    {
        int n = arr.length;
        int[] diff = new int[n + 1];
        int flips = 0;
        int ops = 0;

        for(int i = 0; i < n; i++)
        {
            flips ^= diff[i];
            int current = arr[i] ^ flips;

            if(current == 0)
            {
                if(i + k > n)
                {
                    return -1;
                }
                ops++;
                flips ^= 1;
                diff[i + k] ^= 1;
            }
        }
        return ops;
    }
}