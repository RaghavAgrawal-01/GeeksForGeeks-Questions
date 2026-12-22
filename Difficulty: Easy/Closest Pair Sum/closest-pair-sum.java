class Solution
{
    public ArrayList<Integer> sumClosest(int[] arr, int target)
    {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        if(n < 2)
        {
            return ans;
        }

        Arrays.sort(arr);

        int left = 0;
        int right = n - 1;
        int bestDiff = Integer.MAX_VALUE;
        int bestGap = -1;
        int bestA = 0;
        int bestB = 0;

        while(left < right)
        {
            int a = arr[left];
            int b = arr[right];
            int sum = a + b;
            int diff = Math.abs(target - sum);
            int gap = b - a;

            if(diff < bestDiff || (diff == bestDiff && gap > bestGap))
            {
                bestDiff = diff;
                bestGap = gap;
                bestA = a;
                bestB = b;
            }

            if(sum < target)
            {
                left++;
            }
            else if(sum > target)
            {
                right--;
            }
            else
            {
                left++;
            }
        }

        ans.add(bestA);
        ans.add(bestB);
        return ans;
    }
}