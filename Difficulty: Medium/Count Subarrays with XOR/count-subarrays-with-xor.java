class Solution
{
    public long subarrayXor(int arr[], int k)
    {
        HashMap<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);

        int prefix = 0;
        long count = 0L;

        for(int val : arr)
        {
            prefix ^= val;
            int need = prefix ^ k;
            if(freq.containsKey(need))
            {
                count += freq.get(need);
            }
            freq.put(prefix, freq.getOrDefault(prefix, 0) + 1);
        }

        return count;
    }
}