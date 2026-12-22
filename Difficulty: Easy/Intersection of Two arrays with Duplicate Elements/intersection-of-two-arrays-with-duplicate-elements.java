class Solution
{
    public ArrayList<Integer> intersect(int[] a, int[] b)
    {
        HashSet<Integer> setA = new HashSet<>();
        for(int x : a)
        {
            setA.add(x);
        }

        HashSet<Integer> added = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int x : b)
        {
            if(setA.contains(x) && added.add(x))
            {
                ans.add(x);
            }
        }

        return ans;
    }
}