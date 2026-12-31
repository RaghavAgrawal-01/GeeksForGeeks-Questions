import java.util.Arrays;

class kQueues
{
    private final int[] arr;
    private final int[] front;
    private final int[] rear;
    private final int[] next;
    private int free;

    kQueues(int n, int k)
    {
        arr = new int[n];
        front = new int[k];
        rear = new int[k];
        next = new int[n];

        Arrays.fill(front, -1);
        Arrays.fill(rear, -1);

        for(int i = 0; i < n - 1; i++)
        {
            next[i] = i + 1;
        }
        next[n - 1] = -1;
        free = 0;
    }

    void enqueue(int x, int i)
    {
        if(isFull())
        {
            return;
        }

        int idx = free;
        free = next[idx];

        arr[idx] = x;
        next[idx] = -1;

        if(front[i] == -1)
        {
            front[i] = idx;
            rear[i] = idx;
        }
        else
        {
            next[rear[i]] = idx;
            rear[i] = idx;
        }
    }

    int dequeue(int i)
    {
        if(isEmpty(i))
        {
            return -1;
        }

        int idx = front[i];
        int val = arr[idx];

        front[i] = next[idx];
        if(front[i] == -1)
        {
            rear[i] = -1;
        }

        next[idx] = free;
        free = idx;

        return val;
    }

    boolean isEmpty(int i)
    {
        return front[i] == -1;
    }

    boolean isFull()
    {
        return free == -1;
    }
}