class Solution {
    public String reverse(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++) {
            st.push(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder(s.length());
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.toString();
    }
}