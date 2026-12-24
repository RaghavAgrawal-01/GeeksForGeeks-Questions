class Solution
{
    public int countSubarray(int[] arr)
    {
        HashMap<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);

        int prefix = 0;
        int count = 0;

        for(int val : arr)
        {
            prefix += (val == 1) ? 1 : -1;
            if(freq.containsKey(prefix))
            {
                count += freq.get(prefix);
            }
            freq.put(prefix, freq.getOrDefault(prefix, 0) + 1);
        }
        return count;
    }
}