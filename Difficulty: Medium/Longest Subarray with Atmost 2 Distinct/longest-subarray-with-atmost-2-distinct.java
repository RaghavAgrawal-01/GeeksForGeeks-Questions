class Solution
{
    public int totalElements(int[] arr)
    {
        int n = arr.length;
        HashMap<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int best = 0;

        for(int right = 0; right < n; right++)
        {
            int x = arr[right];
            freq.put(x, freq.getOrDefault(x, 0) + 1);
            while(freq.size() > 2)
            {
                int out = arr[left];
                int count = freq.get(out) - 1;
                if(count == 0)
                {
                    freq.remove(out);
                }
                else
                {
                    freq.put(out, count);
                }
                left++;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}