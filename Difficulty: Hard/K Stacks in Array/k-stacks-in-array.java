class kStacks {
    private int[] arr;
    private int[] top;
    private int[] next;
    private int free;

    public kStacks(int n, int k) {
        arr = new int[n];
        top = new int[k];
        next = new int[n];

        Arrays.fill(top, -1);
        for(int i = 0; i < n - 1; i++) {
            next[i] = i + 1;
        }
        next[n - 1] = -1;
        free = 0;
    }

    public void push(int x, int i) {
        if(free == -1) {
            return;
        }
        int idx = free;
        free = next[idx];
        arr[idx] = x;
        next[idx] = top[i];
        top[i] = idx;
    }

    public int pop(int i) {
        if(top[i] == -1) {
            return -1;
        }
        int idx = top[i];
        top[i] = next[idx];
        next[idx] = free;
        free = idx;
        return arr[idx];
    }
}