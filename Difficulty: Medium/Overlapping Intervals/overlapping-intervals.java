class Solution
{
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr)
    {
        ArrayList<ArrayList<Integer>> merged = new ArrayList<>();
        if(arr == null || arr.length == 0)
        {
            return merged;
        }

        Arrays.sort(arr, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        int curStart = arr[0][0];
        int curEnd = arr[0][1];

        for(int i = 1; i < arr.length; i++)
        {
            int start = arr[i][0];
            int end = arr[i][1];
            if(start <= curEnd)
            {
                if(end > curEnd)
                {
                    curEnd = end;
                }
            }
            else
            {
                ArrayList<Integer> interval = new ArrayList<>(2);
                interval.add(curStart);
                interval.add(curEnd);
                merged.add(interval);
                curStart = start;
                curEnd = end;
            }
        }

        ArrayList<Integer> last = new ArrayList<>(2);
        last.add(curStart);
        last.add(curEnd);
        merged.add(last);

        return merged;
    }
}