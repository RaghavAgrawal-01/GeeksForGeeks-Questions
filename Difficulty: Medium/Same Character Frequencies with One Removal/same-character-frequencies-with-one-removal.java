class Solution
{
    public boolean sameFreq(String s)
    {
        if(s == null || s.length() <= 1)
        {
            return true;
        }

        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++)
        {
            freq[s.charAt(i) - 'a']++;
        }

        HashMap<Integer, Integer> freqCount = new HashMap<>();
        for(int f : freq)
        {
            if(f > 0)
            {
                freqCount.put(f, freqCount.getOrDefault(f, 0) + 1);
            }
        }

        int distinct = freqCount.size();
        if(distinct == 1)
        {
            return true;
        }
        if(distinct > 2)
        {
            return false;
        }

        int[] keys = new int[2];
        int idx = 0;
        for(int k : freqCount.keySet())
        {
            keys[idx++] = k;
        }

        int f1 = Math.min(keys[0], keys[1]);
        int f2 = Math.max(keys[0], keys[1]);
        int c1 = freqCount.get(f1);
        int c2 = freqCount.get(f2);

        if(f1 == 1 && c1 == 1)
        {
            return true;
        }
        if(f2 == f1 + 1 && c2 == 1)
        {
            return true;
        }
        return false;
    }
}