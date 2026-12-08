class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        int n = s.length;
        int[][] meetings = new int[n][3];
        for(int i = 0; i < n; i++) {
            meetings[i][0] = f[i];
            meetings[i][1] = i + 1;
            meetings[i][2] = s[i];
        }

        Arrays.sort(meetings, (a, b) -> {
            if(a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        ArrayList<Integer> ans = new ArrayList<>();
        int lastFinish = -1;
        for(int i = 0; i < n; i++) {
            int finish = meetings[i][0];
            int idx = meetings[i][1];
            int start = meetings[i][2];
            if(start > lastFinish) {
                ans.add(idx);
                lastFinish = finish;
            }
        }

        Collections.sort(ans);
        return ans;
    }
}