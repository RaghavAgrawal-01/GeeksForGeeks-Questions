class Solution
{
    public void nearlySorted(int[] arr, int k)
    {
        int n = arr.length;
        if(k == 0 || n <= 1)
        {
            return;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int limit = Math.min(n, k + 1);

        for(int i = 0; i < limit; i++)
        {
            pq.offer(arr[i]);
        }

        int idx = 0;
        for(int i = limit; i < n; i++)
        {
            arr[idx++] = pq.poll();
            pq.offer(arr[i]);
        }

        while(!pq.isEmpty())
        {
            arr[idx++] = pq.poll();
        }
    }
}