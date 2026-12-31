import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class Solution
{
    public Deque<Integer> dqInsertion(List<Integer> arr)
    {
        Deque<Integer> dq = new ArrayDeque<>(arr.size());
        for(int x : arr)
        {
            dq.offerLast(x);
        }
        return dq;
    }
}