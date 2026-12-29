class Solution
{
    public int longestSubarray(int[] arr, int k)
    {
        HashMap<Long, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0L, -1);
        long prefix = 0;
        long target = k;
        int maxLen = 0;
        for(int i = 0; i < arr.length; i++)
        {
            prefix += arr[i];
            long need = prefix - target;
            if(firstIndex.containsKey(need))
            {
                int len = i - firstIndex.get(need);
                if(len > maxLen)
                {
                    maxLen = len;
                }
            }
            if(!firstIndex.containsKey(prefix))
            {
                firstIndex.put(prefix, i);
            }
        }
        return maxLen;
    }
}