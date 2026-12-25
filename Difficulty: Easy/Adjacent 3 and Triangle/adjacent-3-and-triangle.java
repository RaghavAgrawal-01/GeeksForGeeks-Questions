class Solution
{
    public ArrayList<Integer> canMakeTriangle(int[] arr)
    {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>(Math.max(0, n - 2));

        for(int i = 0; i < n - 2; i++)
        {
            long a = arr[i];
            long b = arr[i + 1];
            long c = arr[i + 2];

            if(a + b > c && a + c > b && b + c > a)
            {
                ans.add(1);
            }
            else
            {
                ans.add(0);
            }
        }

        return ans;
    }
}