class Solution
{
    public int[] findSplit(int[] arr)
    {
        int n = arr.length;
        long total = 0;

        for(int x : arr)
        {
            total += x;
        }

        if(total % 3 != 0)
        {
            return new int[]{-1, -1};
        }

        long target = total / 3;
        long prefix = 0;
        int i = -1;
        int j = -1;

        for(int idx = 0; idx < n; idx++)
        {
            prefix += arr[idx];
            if(prefix == target && i == -1)
            {
                i = idx;
            }
            else if(prefix == 2 * target && i != -1 && j == -1 && idx < n - 1)
            {
                j = idx;
                break;
            }
        }

        if(i != -1 && j != -1)
        {
            return new int[]{i, j};
        }

        return new int[]{-1, -1};
    }
}