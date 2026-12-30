import java.util.Arrays;

class Solution
{
    public int minTime(int[] times)
    {
        int n = times.length;
        Arrays.sort(times);

        if(n == 1)
        {
            return times[0];
        }
        if(n == 2)
        {
            return times[1];
        }
        if(n == 3)
        {
            return times[0] + times[1] + times[2];
        }

        int total = 0;
        int i = n - 1;

        while(i >= 3)
        {
            int option1 = times[1] + times[0] + times[i] + times[1];
            int option2 = times[i] + times[0] + times[i - 1] + times[0];
            total += Math.min(option1, option2);
            i -= 2;
        }

        if(i == 2)
        {
            total += times[0] + times[1] + times[2];
        }
        else if(i == 1)
        {
            total += times[1];
        }

        return total;
    }
}