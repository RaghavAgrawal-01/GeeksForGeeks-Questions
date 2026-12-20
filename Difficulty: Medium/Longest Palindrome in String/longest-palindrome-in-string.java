class Solution
{
    static String longestPalindrome(String s)
    {
        int n = s.length();
        if(n <= 1)
        {
            return s;
        }
        int bestStart = 0;
        int bestLen = 1;
        for(int i = 0; i < n; i++)
        {
            int left = i;
            int right = i;
            while(left >= 0 && right < n && s.charAt(left) == s.charAt(right))
            {
                int curLen = right - left + 1;
                if(curLen > bestLen)
                {
                    bestStart = left;
                    bestLen = curLen;
                }
                left--;
                right++;
            }
            left = i;
            right = i + 1;
            while(left >= 0 && right < n && s.charAt(left) == s.charAt(right))
            {
                int curLen = right - left + 1;
                if(curLen > bestLen)
                {
                    bestStart = left;
                    bestLen = curLen;
                }
                left--;
                right++;
            }
        }
        return s.substring(bestStart, bestStart + bestLen);
    }
}