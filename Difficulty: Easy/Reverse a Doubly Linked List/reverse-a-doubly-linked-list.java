/*
class Node {
    int data;
    Node next;
    Node prev;
    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution
{
    public Node reverse(Node head)
    {
        if(head == null || head.next == null)
        {
            return head;
        }

        Node curr = head;
        Node newHead = null;

        while(curr != null)
        {
            Node nextNode = curr.next;
            curr.next = curr.prev;
            curr.prev = nextNode;
            newHead = curr;
            curr = nextNode;
        }
        return newHead;
    }
}