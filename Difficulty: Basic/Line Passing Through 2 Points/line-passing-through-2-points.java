class Solution
{
    public String getLine(int x1, int y1, int x2, int y2)
    {
        long a = (long) y2 - y1;
        long b = (long) x1 - x2;
        long c = a * x1 + b * y1;

        char sign = (b >= 0L) ? '+' : '-';
        return a + "x" + sign + Math.abs(b) + "y=" + c;
    }
}