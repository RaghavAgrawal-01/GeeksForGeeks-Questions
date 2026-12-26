class Solution
{
    public int maxWater(int arr[])
    {
        int n = arr.length;
        if(n < 2)
        {
            return 0;
        }
        int left = 0;
        int right = n - 1;
        int best = 0;
        while(left < right)
        {
            int width = right - left;
            int height = Math.min(arr[left], arr[right]);
            best = Math.max(best, width * height);

            if(arr[left] < arr[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return best;
    }
}