class Solution
{
    public int longCommSubstr(String s1, String s2)
    {
        int n = s1.length();
        int m = s2.length();
        if(n == 0 || m == 0)
        {
            return 0;
        }

        if(n < m)
        {
            String tmp = s1;
            s1 = s2;
            s2 = tmp;
            int tLen = n;
            n = m;
            m = tLen;
        }

        int[] dp = new int[m + 1];
        int best = 0;

        for(int i = 0; i < n; i++)
        {
            char c1 = s1.charAt(i);
            int prev = 0;
            for(int j = 0; j < m; j++)
            {
                int temp = dp[j + 1];
                if(c1 == s2.charAt(j))
                {
                    int cur = prev + 1;
                    dp[j + 1] = cur;
                    if(cur > best)
                    {
                        best = cur;
                    }
                }
                else
                {
                    dp[j + 1] = 0;
                }
                prev = temp;
            }
        }

        return best;
    }
}