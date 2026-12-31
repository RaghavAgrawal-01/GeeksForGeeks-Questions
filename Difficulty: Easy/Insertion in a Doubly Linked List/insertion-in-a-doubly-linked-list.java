/* Structure of Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;
    Node(int data) {
        this.data = data;
        next = prev = null;
    }
}
*/
class Solution
{
    Node insertAtPos(Node head, int p, int x)
    {
        if(head == null)
        {
            return null;
        }

        Node curr = head;
        for(int i = 0; i < p && curr != null; i++)
        {
            curr = curr.next;
        }

        if(curr == null)
        {
            return head;
        }

        Node newNode = new Node(x);
        Node nextNode = curr.next;

        newNode.next = nextNode;
        newNode.prev = curr;
        curr.next = newNode;
        if(nextNode != null)
        {
            nextNode.prev = newNode;
        }

        return head;
    }
}