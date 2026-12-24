class Solution
{
    public int equalSumSpan(int[] a1, int[] a2)
    {
        HashMap<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);

        int diff = 0;
        int best = 0;

        for(int i = 0; i < a1.length; i++)
        {
            diff += a1[i] - a2[i];
            if(firstSeen.containsKey(diff))
            {
                int len = i - firstSeen.get(diff);
                if(len > best)
                {
                    best = len;
                }
            }
            else
            {
                firstSeen.put(diff, i);
            }
        }

        return best;
    }
}