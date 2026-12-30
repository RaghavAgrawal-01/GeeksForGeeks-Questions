/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/


class Solution
{
    public Node sort(Node head)
    {
        if(head == null || head.next == null)
        {
            return head;
        }

        Node ascDummy = new Node(0);
        Node ascTail = ascDummy;
        Node descDummy = new Node(0);
        Node descTail = descDummy;

        Node curr = head;
        boolean isAsc = true;

        while(curr != null)
        {
            Node next = curr.next;
            curr.next = null;

            if(isAsc)
            {
                ascTail.next = curr;
                ascTail = curr;
            }
            else
            {
                descTail.next = curr;
                descTail = curr;
            }

            isAsc = !isAsc;
            curr = next;
        }

        Node descHead = reverse(descDummy.next);
        return merge(ascDummy.next, descHead);
    }

    private Node reverse(Node head)
    {
        Node prev = null;
        Node curr = head;

        while(curr != null)
        {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    private Node merge(Node h1, Node h2)
    {
        Node dummy = new Node(0);
        Node tail = dummy;

        while(h1 != null && h2 != null)
        {
            if(h1.data <= h2.data)
            {
                tail.next = h1;
                h1 = h1.next;
            }
            else
            {
                tail.next = h2;
                h2 = h2.next;
            }
            tail = tail.next;
        }
        tail.next = (h1 != null) ? h1 : h2;
        return dummy.next;
    }
}