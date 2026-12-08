class Solution {
    public String smallestNumber(int s, int d) {
        if(s <= 0 || s > 9 * d) {
            return "-1";
        }

        int[] digits = new int[d];
        int rem = s;

        for(int i = d - 1; i > 0; i--) {
            int take = Math.min(9, rem - 1);
            if(take < 0) {
                take = 0;
            }
            digits[i] = take;
            rem -= take;
        }

        digits[0] = rem;

        StringBuilder sb = new StringBuilder(d);
        for(int i = 0; i < d; i++) {
            sb.append(digits[i]);
        }
        return sb.toString();
    }
}