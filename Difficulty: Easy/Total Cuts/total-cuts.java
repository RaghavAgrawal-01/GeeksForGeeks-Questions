class Solution
{
    public int totalCuts(ArrayList<Integer> a, int k)
    {
        int n = a.size();
        if(n < 2)
        {
            return 0;
        }

        int[] suffixMin = new int[n];
        int curMin = a.get(n - 1);
        for(int i = n - 1; i >= 0; i--)
        {
            int val = a.get(i);
            if(val < curMin)
            {
                curMin = val;
            }
            suffixMin[i] = curMin;
        }

        int prefixMax = a.get(0);
        int cuts = 0;
        for(int i = 0; i < n - 1; i++)
        {
            int val = a.get(i);
            if(val > prefixMax)
            {
                prefixMax = val;
            }
            if(prefixMax + suffixMin[i + 1] >= k)
            {
                cuts++;
            }
        }
        return cuts;
    }
}