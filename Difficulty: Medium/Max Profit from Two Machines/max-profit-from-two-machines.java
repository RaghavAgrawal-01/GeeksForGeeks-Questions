class Solution
{
    public int maxProfit(int x, int y, int[] a, int[] b)
    {
        int n = a.length;
        int[] diff = new int[n];
        long total = 0;

        for(int i = 0; i < n; i++)
        {
            total += b[i];
            diff[i] = a[i] - b[i];
        }

        Arrays.sort(diff);

        int minA = Math.max(0, n - y);
        int maxA = Math.min(n, x);

        int picked = 0;
        for(int i = n - 1; i >= 0; i--)
        {
            if(picked < maxA && diff[i] > 0)
            {
                total += diff[i];
                picked++;
            }
            else if(picked < minA)
            {
                total += diff[i];
                picked++;
            }
            else
            {
                break;
            }
        }
        return (int) total;
    }
}