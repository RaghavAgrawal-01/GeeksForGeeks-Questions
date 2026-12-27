class Solution
{
    public boolean canSplit(int arr[])
    {
        long total = 0;
        for(int x : arr)
        {
            total += x;
        }

        if(total % 2 != 0)
        {
            return false;
        }

        long target = total / 2;
        long prefix = 0;
        for(int i = 0; i < arr.length - 1; i++)
        {
            prefix += arr[i];
            if(prefix == target)
            {
                return true;
            }
        }

        return false;
    }
}