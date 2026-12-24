class Solution
{
    public int longestEqualK(int[] arr, int k)
    {
        int n = arr.length;
        long[] prefix = new long[n + 1];
        for(int i = 0; i < n; i++)
        {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        ArrayDeque<Integer> dq = new ArrayDeque<>();
        long limit = k;
        int left = 0;
        int best = 1;

        for(int right = 0; right < n; right++)
        {
            while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[right])
            {
                dq.pollLast();
            }
            dq.offerLast(right);

            while(left <= right)
            {
                while(!dq.isEmpty() && dq.peekFirst() < left)
                {
                    dq.pollFirst();
                }
                long mx = arr[dq.peekFirst()];
                long length = right - left + 1;
                long sum = prefix[right + 1] - prefix[left];
                long cost = mx * length - sum;

                if(cost <= limit)
                {
                    break;
                }
                left++;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}