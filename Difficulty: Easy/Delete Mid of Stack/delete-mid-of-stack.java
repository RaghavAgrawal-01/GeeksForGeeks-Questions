class Solution {
    public void deleteMid(Stack<Integer> s) {
        int n = s.size();
        int popsBeforeMid = n - ((n + 1) / 2);
        removeMid(s, 0, popsBeforeMid);
    }

    private void removeMid(Stack<Integer> s, int currPops, int popsBeforeMid) {
        if(currPops == popsBeforeMid) {
            if(!s.isEmpty()) {
                s.pop();
            }
            return;
        }
        int top = s.pop();
        removeMid(s, currPops + 1, popsBeforeMid);
        s.push(top);
    }
}