class Solution
{
    public int cntSubarrays(int[] arr, int k)
    {
        HashMap<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);

        int prefix = 0;
        int count = 0;

        for(int val : arr)
        {
            prefix += val;
            int need = prefix - k;
            if(freq.containsKey(need))
            {
                count += freq.get(need);
            }
            freq.put(prefix, freq.getOrDefault(prefix, 0) + 1);
        }

        return count;
    }
}