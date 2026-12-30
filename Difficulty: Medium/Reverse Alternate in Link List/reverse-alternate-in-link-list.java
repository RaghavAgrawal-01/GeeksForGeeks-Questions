/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} */



class Solution
{
    public void rearrange(Node head)
    {
        if(head == null || head.next == null)
        {
            return;
        }
        Node odd = head;
        Node even = head.next;
        Node evenHead = even;
        while(even != null && even.next != null)
        {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }
        odd.next = null;
        Node prev = null;
        Node curr = evenHead;
        while(curr != null)
        {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        odd.next = prev;
    }
}