class Solution
{
    public int latticePoints(int r)
    {
        if(r == 0)
        {
            return 0;
        }

        int ans = 4;
        long r2 = (long) r * r;

        for(int x = 1; x < r; x++)
        {
            long y2 = r2 - (long) x * x;
            long y = (long) Math.sqrt(y2);
            while((y + 1) * (y + 1) <= y2)
            {
                y++;
            }
            while(y * y > y2)
            {
                y--;
            }
            if(y * y == y2)
            {
                ans += 4;
            }
        }

        return ans;
    }
}