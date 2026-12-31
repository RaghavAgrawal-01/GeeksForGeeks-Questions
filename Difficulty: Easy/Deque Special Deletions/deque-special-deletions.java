import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution
{
    public void eraseAt(ArrayDeque<Integer> deq, int x)
    {
        int n = deq.size();
        if(x < 0 || x >= n)
        {
            return;
        }

        for(int i = 0; i < x; i++)
        {
            deq.offerLast(deq.pollFirst());
        }

        deq.pollFirst();

        int rem = n - x - 1;
        for(int i = 0; i < rem; i++)
        {
            deq.offerLast(deq.pollFirst());
        }
    }

    public void eraseInRange(ArrayDeque<Integer> deq, int start, int end)
    {
        if(start == end)
        {
            return;
        }

        int n = deq.size();
        List<Integer> kept = new ArrayList<>(n);
        int idx = 0;
        for(int val : deq)
        {
            if(idx < start || idx >= end)
            {
                kept.add(val);
            }
            idx++;
        }

        deq.clear();
        deq.addAll(kept);
    }

    public void eraseAll(ArrayDeque<Integer> deq)
    {
        deq.clear();
    }
}