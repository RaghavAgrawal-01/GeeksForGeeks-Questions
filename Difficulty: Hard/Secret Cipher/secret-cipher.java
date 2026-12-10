class Solution {
    public String compress(String s) {
        int n = s.length();
        long mod1 = 1000000007L;
        long mod2 = 1000000009L;
        long base1 = 131L;
        long base2 = 137L;

        long[] h1 = new long[n + 1];
        long[] h2 = new long[n + 1];
        long[] p1 = new long[n + 1];
        long[] p2 = new long[n + 1];
        p1[0] = 1L;
        p2[0] = 1L;

        for(int i = 0; i < n; i++) {
            long c = s.charAt(i);
            h1[i + 1] = (h1[i] * base1 + c) % mod1;
            h2[i + 1] = (h2[i] * base2 + c) % mod2;
            p1[i + 1] = (p1[i] * base1) % mod1;
            p2[i + 1] = (p2[i] * base2) % mod2;
        }

        StringBuilder sb = new StringBuilder();
        int i = n - 1;
        while(i >= 0) {
            int len = i + 1;
            if((len & 1) == 0) {
                int half = len >> 1;
                long left1 = h1[half];
                long right1 = (h1[len] - (h1[half] * p1[half]) % mod1 + mod1) % mod1;
                long left2 = h2[half];
                long right2 = (h2[len] - (h2[half] * p2[half]) % mod2 + mod2) % mod2;

                if(left1 == right1 && left2 == right2) {
                    sb.append('*');
                    i = half - 1;
                    continue;
                }
            }
            sb.append(s.charAt(i));
            i--;
        }

        return sb.reverse().toString();
    }
}