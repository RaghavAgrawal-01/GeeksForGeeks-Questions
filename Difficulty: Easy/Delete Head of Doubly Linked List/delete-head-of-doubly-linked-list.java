/*
class Node {
    int data;
    Node next;
    Node prev;

    Node(int x) {
        data = x;
        next = null;
        prev = null;
    }
}
*/
class Solution
{
    public Node deleteHead(Node head)
    {
        if(head == null || head.next == null)
        {
            return null;
        }

        Node newHead = head.next;
        newHead.prev = null;
        head.next = null;

        return newHead;
    }
}