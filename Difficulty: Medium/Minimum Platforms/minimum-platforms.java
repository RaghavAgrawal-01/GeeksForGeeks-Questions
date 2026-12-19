class Solution
{
    public int minPlatform(int arr[], int dep[])
    {
        int n = arr.length;
        if(n == 0)
        {
            return 0;
        }

        Arrays.sort(arr);
        Arrays.sort(dep);

        int i = 0;
        int j = 0;
        int platforms = 0;
        int ans = 0;

        while(i < n)
        {
            if(arr[i] <= dep[j])
            {
                platforms++;
                if(platforms > ans)
                {
                    ans = platforms;
                }
                i++;
            }
            else
            {
                platforms--;
                j++;
            }
        }
        return ans;
    }
}