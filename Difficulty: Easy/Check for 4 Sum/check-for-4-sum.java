class Solution
{
    public boolean fourSum(int[] arr, int x)
    {
        int n = arr.length;
        if(n < 4)
        {
            return false;
        }

        Arrays.sort(arr);
        long target = x;

        for(int i = 0; i < n - 3; i++)
        {
            if(i > 0 && arr[i] == arr[i - 1])
            {
                continue;
            }

            for(int j = i + 1; j < n - 2; j++)
            {
                if(j > i + 1 && arr[j] == arr[j - 1])
                {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while(left < right)
                {
                    long sum = (long) arr[i] + arr[j] + arr[left] + arr[right];
                    if(sum == target)
                    {
                        return true;
                    }
                    else if(sum < target)
                    {
                        left++;
                    }
                    else
                    {
                        right--;
                    }
                }
            }
        }

        return false;
    }
}