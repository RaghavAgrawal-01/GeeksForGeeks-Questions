/* Linked List Node Structure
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
    public Node swapKth(Node head, int k)
    {
        if(head == null || k <= 0)
        {
            return head;
        }

        int n = 0;
        Node curr = head;
        while(curr != null)
        {
            n++;
            curr = curr.next;
        }

        if(k > n)
        {
            return head;
        }

        int kEnd = n - k + 1;
        if(k == kEnd)
        {
            return head;
        }

        Node prevX = null;
        Node x = head;
        for(int i = 1; i < k; i++)
        {
            prevX = x;
            x = x.next;
        }

        Node prevY = null;
        Node y = head;
        for(int i = 1; i < kEnd; i++)
        {
            prevY = y;
            y = y.next;
        }

        if(prevX != null)
        {
            prevX.next = y;
        }
        if(prevY != null)
        {
            prevY.next = x;
        }

        Node temp = x.next;
        x.next = y.next;
        y.next = temp;

        if(k == 1)
        {
            head = y;
        }
        else if(kEnd == 1)
        {
            head = x;
        }

        return head;
    }
}