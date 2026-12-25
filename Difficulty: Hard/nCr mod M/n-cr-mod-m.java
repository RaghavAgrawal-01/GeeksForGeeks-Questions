class Solution
{
    private static final int MOD = 1_000_003;
    private static long[] fact;
    private static long[] invFact;

    private static void init()
    {
        if(fact != null)
        {
            return;
        }

        fact = new long[MOD];
        invFact = new long[MOD];
        fact[0] = 1L;

        for(int i = 1; i < MOD; i++)
        {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        invFact[MOD - 1] = modPow(fact[MOD - 1], MOD - 2L);
        for(int i = MOD - 1; i >= 1; i--)
        {
            invFact[i - 1] = (invFact[i] * i) % MOD;
        }
    }

    private static long modPow(long base, long exp)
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

    private long nCrSmall(int n, int r)
    {
        if(r < 0 || r > n)
        {
            return 0L;
        }
        return (((fact[n] * invFact[r]) % MOD) * invFact[n - r]) % MOD;
    }

    public int nCr(int n, int r)
    {
        if(r < 0 || r > n)
        {
            return 0;
        }
        init();

        long ans = 1L;
        long nn = n;
        long rr = r;

        while(nn > 0 || rr > 0)
        {
            int ni = (int) (nn % MOD);
            int ri = (int) (rr % MOD);
            if(ri > ni)
            {
                return 0;
            }
            ans = (ans * nCrSmall(ni, ri)) % MOD;
            nn /= MOD;
            rr /= MOD;
        }

        return (int) ans;
    }
}