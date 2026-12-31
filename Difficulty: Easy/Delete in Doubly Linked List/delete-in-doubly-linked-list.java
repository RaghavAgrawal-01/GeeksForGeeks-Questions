/*
class Node {
    int data;
    Node next;
    Node prev;

    Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}
*/
class Solution
{
    public Node delPos(Node head, int k)
    {
        if(head == null || k <= 0)
        {
            return head;
        }

        Node curr = head;
        for(int i = 1; i < k && curr != null; i++)
        {
            curr = curr.next;
        }

        if(curr == null)
        {
            return head;
        }

        if(curr.prev != null)
        {
            curr.prev.next = curr.next;
        }
        else
        {
            head = curr.next;
        }

        if(curr.next != null)
        {
            curr.next.prev = curr.prev;
        }
        return head;
    }
}