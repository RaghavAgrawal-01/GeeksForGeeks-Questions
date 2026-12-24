class Solution
{
    private static class Node
    {
        int sum;
        int idx;

        Node(int sum, int idx)
        {
            this.sum = sum;
            this.idx = idx;
        }
    }

    public int longestSubarray(int[] arr, int k)
    {
        ArrayList<Node> mins = new ArrayList<>();
        mins.add(new Node(0, -1));

        int pref = 0;
        int best = 0;

        for(int i = 0; i < arr.length; i++)
        {
            pref += (arr[i] > k) ? 1 : -1;

            int target = pref - 1;
            int lo = 0;
            int hi = mins.size();
            while(lo < hi)
            {
                int mid = lo + (hi - lo) / 2;
                if(mins.get(mid).sum <= target)
                {
                    hi = mid;
                }
                else
                {
                    lo = mid + 1;
                }
            }

            if(lo < mins.size())
            {
                int len = i - mins.get(lo).idx;
                if(len > best)
                {
                    best = len;
                }
            }

            if(pref < mins.get(mins.size() - 1).sum)
            {
                mins.add(new Node(pref, i));
            }
        }

        return best;
    }
}