class Solution
{
    private static final long MOD = 1_000_000_007L;

    private long modPow(long base, long exp)
    {
        long res = 1L;
        base %= MOD;
        while(exp > 0)
        {
            if((exp & 1L) == 1L)
            {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }

    public int findNthTerm(int n, int[] arr)
    {
        int k = arr.length;
        if(n < k)
        {
            return (int) (arr[n] % MOD);
        }

        long[] f = new long[n + 1];
        long prod = 1L;
        for(int i = 0; i < k; i++)
        {
            f[i] = arr[i] % MOD;
            prod = (prod * f[i]) % MOD;
        }

        f[k] = prod;
        for(int i = k + 1; i <= n; i++)
        {
            long num = (f[i - 1] * f[i - 1]) % MOD;
            long den = f[i - k - 1];
            if(den != 0L)
            {
                f[i] = (num * modPow(den, MOD - 2L)) % MOD;
            }
            else
            {
                long p = 1L;
                for(int j = i - k; j < i; j++)
                {
                    p = (p * f[j]) % MOD;
                }
                f[i] = p;
            }
        }
        return (int) f[n];
    }
}