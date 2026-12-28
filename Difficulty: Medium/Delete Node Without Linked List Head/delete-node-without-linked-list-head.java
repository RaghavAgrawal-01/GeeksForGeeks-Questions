class Solution
{
    public void deleteNode(Node x)
    {
        if(x == null || x.next == null)
        {
            return;
        }

        x.data = x.next.data;
        x.next = x.next.next;
    }
}