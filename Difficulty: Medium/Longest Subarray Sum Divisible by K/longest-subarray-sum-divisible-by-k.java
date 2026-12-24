class Solution
{
    int longestSubarrayDivK(int[] arr, int k)
    {
        HashMap<Integer, Integer> remIndex = new HashMap<>();
        remIndex.put(0, -1);

        long prefix = 0;
        int best = 0;

        for(int i = 0; i < arr.length; i++)
        {
            prefix += arr[i];
            int rem = (int) (prefix % k);
            if(rem < 0)
            {
                rem += k;
            }

            if(remIndex.containsKey(rem))
            {
                int len = i - remIndex.get(rem);
                if(len > best)
                {
                    best = len;
                }
            }
            else
            {
                remIndex.put(rem, i);
            }
        }

        return best;
    }
}