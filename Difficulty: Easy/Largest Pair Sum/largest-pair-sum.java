class Solution
{
    public static int pairsum(int[] arr)
    {
        int first = -1;
        int second = -1;

        for(int val : arr)
        {
            if(val > first)
            {
                second = first;
                first = val;
            }
            else if(val > second)
            {
                second = val;
            }
        }

        return first + second;
    }
}