import java.util.ArrayDeque;

class MyDeque
{
    private final ArrayDeque<Integer> dq;

    public MyDeque()
    {
        dq = new ArrayDeque<>();
    }

    public void addFront(int x)
    {
        dq.offerFirst(x);
    }

    public void addBack(int x)
    {
        dq.offerLast(x);
    }

    public int removeFront()
    {
        return dq.isEmpty() ? -1 : dq.pollFirst();
    }

    public int removeBack()
    {
        return dq.isEmpty() ? -1 : dq.pollLast();
    }

    public int elementAtFront()
    {
        return dq.isEmpty() ? -1 : dq.peekFirst();
    }

    public int elementAtBack()
    {
        return dq.isEmpty() ? -1 : dq.peekLast();
    }

    public boolean isEmpty()
    {
        return dq.isEmpty();
    }

    public int size()
    {
        return dq.size();
    }
}