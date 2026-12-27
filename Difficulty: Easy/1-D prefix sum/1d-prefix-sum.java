class Solution
{
    public ArrayList<Integer> prefSum(int[] arr)
    {
        ArrayList<Integer> ans = new ArrayList<>(arr.length);
        int sum = 0;

        for(int x : arr)
        {
            sum += x;
            ans.add(sum);
        }
        return ans;
    }
}