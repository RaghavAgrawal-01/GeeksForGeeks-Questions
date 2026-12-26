class Solution
{
    public ArrayList<Integer> countDistinct(int[] arr, int k)
    {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>(Math.max(0, n - k + 1));
        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int i = 0; i < n; i++)
        {
            int x = arr[i];
            freq.put(x, freq.getOrDefault(x, 0) + 1);

            if(i >= k)
            {
                int out = arr[i - k];
                int count = freq.get(out) - 1;
                if(count == 0)
                {
                    freq.remove(out);
                }
                else
                {
                    freq.put(out, count);
                }
            }

            if(i >= k - 1)
            {
                ans.add(freq.size());
            }
        }

        return ans;
    }
}