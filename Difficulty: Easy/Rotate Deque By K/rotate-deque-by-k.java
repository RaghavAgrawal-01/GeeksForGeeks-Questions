import java.util.Deque;

class Solution
{
    public static void rotateDeque(Deque<Integer> dq, int type, int k)
    {
        int n = dq.size();
        k %= n;
        if(k == 0)
        {
            return;
        }

        if(type == 1)
        {
            for(int i = 0; i < k; i++)
            {
                dq.addFirst(dq.removeLast());
            }
        }
        else if(type == 2)
        {
            for(int i = 0; i < k; i++)
            {
                dq.addLast(dq.removeFirst());
            }
        }
    }
}