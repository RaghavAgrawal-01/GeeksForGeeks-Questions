class Solution {
    public boolean hasGeekyTriplet(int[] arr) {
        int n = arr.length;
        if(n < 3) {
            return false;
        }
        int third = Integer.MIN_VALUE;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = n - 1; i >= 0; i--)
        {
            int val = arr[i];
            if(val < third){
                return true;
            }
            while(!stack.isEmpty() && stack.peek() < val){
                third = stack.pop();
            }
            stack.push(val);
        }
        return false;
    }
}