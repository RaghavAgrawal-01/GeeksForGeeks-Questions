class Solution
{
    public ArrayList<Integer> largestPermutation(int[] arr)
    {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        int curMax = arr[0];
        dq.addLast(arr[0]);

        for(int i = 1; i < arr.length; i++)
        {
            int val = arr[i];
            if(val >= curMax)
            {
                dq.addFirst(val);
                curMax = val;
            }
            else
            {
                dq.addLast(val);
            }
        }

        return new ArrayList<>(dq);
    }
}