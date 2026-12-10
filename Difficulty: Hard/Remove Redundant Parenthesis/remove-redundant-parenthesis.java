class Solution {
    public String removeBrackets(String s) {
        int n = s.length();
        int[] match = new int[n];
        boolean[] hasPM = new boolean[n];
        boolean[] hasMD = new boolean[n];

        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(ch == '(') {
                st.push(i);
            }
            else if(ch == ')') {
                int l = st.pop();
                match[l] = i;
                match[i] = l;
            }
            else if(ch == '+' || ch == '-') {
                if(!st.isEmpty()) {
                    hasPM[st.peek()] = true;
                }
            }
            else if(ch == '*' || ch == '/') {
                if(!st.isEmpty()) {
                    hasMD[st.peek()] = true;
                }
            }
        }

        boolean[] keep = new boolean[n];
        Arrays.fill(keep, true);

        for(int l = 0; l < n; l++) {
            if(s.charAt(l) != '(') {
                continue;
            }
            int r = match[l];
            boolean pm = hasPM[l];
            boolean md = hasMD[l];

            if(!pm && !md) {
                keep[l] = false;
                keep[r] = false;
                continue;
            }

            int li = l - 1;
            while(li >= 0 && !keep[li]) {
                li--;
            }
            char leftCh = li >= 0 ? s.charAt(li) : '\0';

            int ri = r + 1;
            while(ri < n && !keep[ri]) {
                ri++;
            }
            char rightCh = ri < n ? s.charAt(ri) : '\0';

            if(leftCh == '(' && rightCh == ')') {
                keep[l] = false;
                keep[r] = false;
                continue;
            }

            boolean needed = false;
            if(leftCh == '-' && pm) {
                needed = true;
            }
            else if(leftCh == '/') {
                needed = true;
            }
            else if((leftCh == '*' || rightCh == '*' || rightCh == '/') && pm) {
                needed = true;
            }

            if(!needed) {
                keep[l] = false;
                keep[r] = false;
            }
        }

        StringBuilder sb = new StringBuilder(n);
        for(int i = 0; i < n; i++) {
            if(keep[i]) {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}