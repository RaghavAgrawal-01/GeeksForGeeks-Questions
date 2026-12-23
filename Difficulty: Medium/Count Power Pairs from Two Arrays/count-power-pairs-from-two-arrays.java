class Solution
{
    public int countPairs(int[] a, int[] b)
    {
        Arrays.sort(b);
        int m = b.length;
        int cnt1 = 0;
        int cnt2 = 0;
        int cnt3 = 0;
        int cnt4 = 0;
        for(int y : b)
        {
            if(y == 1) cnt1++;
            else if(y == 2) cnt2++;
            else if(y == 3) cnt3++;
            else if(y == 4) cnt4++;
        }
        int ans = 0;
        for(int x : a)
        {
            if(x == 1)
            {
                continue;
            }
            ans += cnt1;
            int lo = 0;
            int hi = m;
            while(lo < hi)
            {
                int mid = lo + (hi - lo) / 2;
                if(b[mid] <= x)
                {
                    lo = mid + 1;
                }
                else
                {
                    hi = mid;
                }
            }
            ans += (m - lo);

            if(x == 2)
            {
                ans -= (cnt3 + cnt4);
            }
            else if(x == 3)
            {
                ans += cnt2;
            }
        }
        return ans;
    }
}