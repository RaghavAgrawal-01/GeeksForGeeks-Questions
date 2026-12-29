class Solution
{
    public ArrayList<Integer> prefSum(int[] arr)
    {
        ArrayList<Integer> prefixSum = new ArrayList<>(arr.length);
        int sum = 0;
        for(int x : arr)
        {
            sum += x;
            prefixSum.add(sum);
        }
        return prefixSum;
    }
}