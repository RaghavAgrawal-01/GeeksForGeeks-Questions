class Solution {
    public static ArrayList<Integer> makeBeautiful(int[] arr) {
        ArrayList<Integer> st = new ArrayList<>();
        for(int x : arr) {
            if(!st.isEmpty()) {
                int top = st.get(st.size() - 1);
                boolean topNeg = top < 0;
                boolean xNeg = x < 0;
                if(topNeg != xNeg) {
                    st.remove(st.size() - 1);
                    continue;
                }
            }
            st.add(x);
        }
        return st;
    }
}