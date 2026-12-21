class Solution
{
    public int countTriplets(int[] arr, int target)
    {
        int n = arr.length;
        long ans = 0L;

        for(int i = 0; i < n - 2; i++)
        {
            int need = target - arr[i];
            int left = i + 1;
            int right = n - 1;

            while(left < right)
            {
                int sum = arr[left] + arr[right];
                if(sum < need)
                {
                    left++;
                }
                else if(sum > need)
                {
                    right--;
                }
                else
                {
                    if(arr[left] == arr[right])
                    {
                        long cnt = right - left + 1;
                        ans += cnt * (cnt - 1) / 2;
                        break;
                    }
                    else
                    {
                        int lVal = arr[left];
                        int rVal = arr[right];
                        long lCnt = 0L;
                        long rCnt = 0L;

                        while(left < right && arr[left] == lVal)
                        {
                            lCnt++;
                            left++;
                        }
                        while(left <= right && arr[right] == rVal)
                        {
                            rCnt++;
                            right--;
                        }
                        ans += lCnt * rCnt;
                    }
                }
            }
        }

        return (int) ans;
    }
}