class Solution {
    ArrayList<Integer> bracketNumbers(String s) {
        ArrayList<Integer> ans = new ArrayList<>();
        Deque<Integer> st = new ArrayDeque<>();
        int cnt = 0;
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '(') {
                cnt++;
                st.push(cnt);
                ans.add(cnt);
            }
            else if(ch == ')') {
                ans.add(st.pop());
            }
        }
        return ans;
    }
}