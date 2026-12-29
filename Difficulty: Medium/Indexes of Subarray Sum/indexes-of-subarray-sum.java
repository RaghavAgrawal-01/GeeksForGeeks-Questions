class Solution
{
    static ArrayList<Integer> subarraySum(int[] arr, int target)
    {
        ArrayList<Integer> ans = new ArrayList<>();
        int left = 0;
        long sum = 0;

        for(int right = 0; right < arr.length; right++)
        {
            sum += arr[right];
            while(sum > target && left <= right)
            {
                sum -= arr[left];
                left++;
            }
            if(sum == target && left <= right)
            {
                ans.add(left + 1);
                ans.add(right + 1);
                return ans;
            }
        }
        ans.add(-1);
        return ans;
    }
}