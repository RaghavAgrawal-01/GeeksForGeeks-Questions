class Solution
{
    public int findSubString(String s)
    {
        int n = s.length();
        boolean[] present = new boolean[26];
        int required = 0;
        for(int i = 0; i < n; i++)
        {
            int idx = s.charAt(i) - 'a';
            if(!present[idx])
            {
                present[idx] = true;
                required++;
            }
        }
        int[] freq = new int[26];
        int formed = 0;
        int left = 0;
        int best = n;
        for(int right = 0; right < n; right++)
        {
            int idx = s.charAt(right) - 'a';
            if(freq[idx] == 0)
            {
                formed++;
            }
            freq[idx]++;
            while(formed == required)
            {
                best = Math.min(best, right - left + 1);
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if(freq[lIdx] == 0)
                {
                    formed--;
                }
                left++;
            }
        }
        return best;
    }
}