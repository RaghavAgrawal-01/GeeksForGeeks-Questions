import java.util.ArrayList;

class Solution
{
    public ArrayList<Integer> rotation(int n)
    {
        Fenwick bit = new Fenwick(n);
        for(int i = 1; i <= n; i++)
        {
            bit.add(i, 1);
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for(int i = 0; i < n; i++)
        {
            ans.add(0);
        }

        int rem = n;
        int curRank = 0;

        for(int k = 1; k <= n; k++)
        {
            curRank = (curRank + k) % rem;
            int pos = bit.findKth(curRank + 1);
            ans.set(pos - 1, k);
            bit.add(pos, -1);
            rem--;
        }

        return ans;
    }

    private static class Fenwick
    {
        private final int n;
        private final int[] tree;
        private final int maxPow;

        Fenwick(int n)
        {
            this.n = n;
            this.tree = new int[n + 1];
            this.maxPow = Integer.highestOneBit(n);
        }

        void add(int idx, int val)
        {
            for(int i = idx; i <= n; i += i & -i)
            {
                tree[i] += val;
            }
        }

        int findKth(int k)
        {
            int idx = 0;
            for(int step = maxPow; step > 0; step >>= 1)
            {
                int next = idx + step;
                if(next <= n && tree[next] < k)
                {
                    k -= tree[next];
                    idx = next;
                }
            }
            return idx + 1;
        }
    }
}