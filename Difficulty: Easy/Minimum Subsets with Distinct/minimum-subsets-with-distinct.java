class Solution
{
    public int minSubsets(int[] arr)
    {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int maxFreq = 0;
        for(int x : arr)
        {
            int count = freq.getOrDefault(x, 0) + 1;
            freq.put(x, count);
            if(count > maxFreq)
            {
                maxFreq = count;
            }
        }
        return maxFreq;
    }
}