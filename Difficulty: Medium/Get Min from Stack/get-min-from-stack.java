class SpecialStack
{
    private ArrayDeque<Integer> stack;
    private ArrayDeque<Integer> minStack;

    public SpecialStack()
    {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int x)
    {
        stack.push(x);
        if(minStack.isEmpty() || x <= minStack.peek())
        {
            minStack.push(x);
        }
    }

    public void pop()
    {
        if(stack.isEmpty())
        {
            return;
        }
        int top = stack.pop();
        if(top == minStack.peek())
        {
            minStack.pop();
        }
    }

    public int peek()
    {
        if(stack.isEmpty())
        {
            return -1;
        }
        return stack.peek();
    }

    public boolean isEmpty()
    {
        return stack.isEmpty();
    }

    public int getMin()
    {
        if(minStack.isEmpty())
        {
            return -1;
        }
        return minStack.peek();
    }
}