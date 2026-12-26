class Solution
{
    public int minDeques(int[] arr)
    {
        int n = arr.length;
        Integer[] order = new Integer[n];
        for(int i = 0; i < n; i++)
        {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(arr[a], arr[b]));

        int[] rank = new int[n];
        for(int r = 0; r < n; r++)
        {
            rank[order[r]] = r;
        }

        int[] leftEnd = new int[n];
        int[] rightEnd = new int[n];
        Arrays.fill(leftEnd, -1);
        Arrays.fill(rightEnd, -1);

        int deques = 0;
        for(int i = 0; i < n; i++)
        {
            int r = rank[i];
            if(r > 0 && rightEnd[r - 1] != -1)
            {
                int start = rightEnd[r - 1];
                rightEnd[r - 1] = -1;
                rightEnd[r] = start;
                leftEnd[start] = r;
            }
            else if(r + 1 < n && leftEnd[r + 1] != -1)
            {
                int end = leftEnd[r + 1];
                leftEnd[r + 1] = -1;
                leftEnd[r] = end;
                rightEnd[end] = r;
            }
            else
            {
                leftEnd[r] = r;
                rightEnd[r] = r;
                deques++;
            }
        }

        return deques;
    }
}