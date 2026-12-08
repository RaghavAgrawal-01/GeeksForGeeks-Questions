class Solution {
    public String chooseSwap(String s) {
        int n = s.length();
        int[] firstPos = new int[26];
        Arrays.fill(firstPos, -1);

        for(int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            if(firstPos[idx] == -1) {
                firstPos[idx] = i;
            }
        }

        for(int i = 0; i < n; i++) {
            char cur = s.charAt(i);
            int curCode = cur - 'a';
            for(int candCode = 0; candCode < curCode; candCode++) {
                if(firstPos[candCode] > i) {
                    char c1 = cur;
                    char c2 = (char) ('a' + candCode);
                    StringBuilder sb = new StringBuilder(n);
                    for(int j = 0; j < n; j++) {
                        char ch = s.charAt(j);
                        if(ch == c1) {
                            sb.append(c2);
                        }
                        else if(ch == c2) {
                            sb.append(c1);
                        }
                        else {
                            sb.append(ch);
                        }
                    }
                    return sb.toString();
                }
            }
        }

        return s;
    }
}