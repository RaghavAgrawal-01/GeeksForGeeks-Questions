/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution
{
    Node deleteNode(Node head, int x)
    {
        if(head == null)
        {
            return null;
        }

        if(x == 1)
        {
            return head.next;
        }

        Node curr = head;
        for(int i = 1; i < x - 1 && curr != null; i++)
        {
            curr = curr.next;
        }

        if(curr != null && curr.next != null)
        {
            curr.next = curr.next.next;
        }
        return head;
    }
}