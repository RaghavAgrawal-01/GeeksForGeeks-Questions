/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        data = x;
        next = null;
        random = null;
    }
}*/

class Solution
{
    public Node cloneLinkedList(Node head)
    {
        if(head == null)
        {
            return null;
        }
        Node curr = head;
        while(curr != null)
        {
            Node copy = new Node(curr.data);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }
        curr = head;
        while(curr != null)
        {
            if(curr.random != null)
            {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }
        Node dummy = new Node(0);
        Node copyTail = dummy;
        curr = head;

        while(curr != null)
        {
            Node copy = curr.next;
            Node nextOrig = copy.next;

            copyTail.next = copy;
            copyTail = copy;

            curr.next = nextOrig;
            curr = nextOrig;
        }
        return dummy.next;
    }
}