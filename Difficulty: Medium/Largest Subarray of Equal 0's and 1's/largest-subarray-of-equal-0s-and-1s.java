class Solution
{
    public int maxLen(int[] arr)
    {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int prefix = 0;
        int best = 0;
        for(int i = 0; i < arr.length; i++)
        {
            prefix += (arr[i] == 1) ? 1 : -1;
            if(firstIndex.containsKey(prefix))
            {
                best = Math.max(best, i - firstIndex.get(prefix));
            }
            else
            {
                firstIndex.put(prefix, i);
            }
        }
        return best;
    }
}