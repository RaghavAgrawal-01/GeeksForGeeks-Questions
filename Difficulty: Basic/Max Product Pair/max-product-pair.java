class Solution
{
    public static int maxProduct(int[] arr)
    {
        long max1 = -1L;
        long max2 = -1L;

        for(int i = 0; i < arr.length; i++)
        {
            long val = arr[i];
            if(val >= max1)
            {
                max2 = max1;
                max1 = val;
            }
            else if(val > max2)
            {
                max2 = val;
            }
        }

        return (int) (max1 * max2);
    }
}