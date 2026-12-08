class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(n, -1));
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = n - 1; i >= 0; i--) {
            int cur = arr[i];
            while(!st.isEmpty() && st.peek() >= cur) {
                st.pop();
            }
            if(!st.isEmpty()) {
                ans.set(i, st.peek());
            }
            st.push(cur);
        }

        return ans;
    }
}