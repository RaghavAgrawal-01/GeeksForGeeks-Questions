/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution
{
    public Node reverseKGroup(Node head, int k)
    {
        if(head == null || k <= 1)
        {
            return head;
        }
        Node dummy = new Node(0);
        dummy.next = head;
        Node groupPrev = dummy;
        while(groupPrev.next != null)
        {
            Node groupStart = groupPrev.next;
            Node kth = groupStart;
            int count = 1;
            while(count < k && kth.next != null)
            {
                kth = kth.next;
                count++;
            }
            Node groupNext = kth.next;
            Node prev = groupNext;
            Node curr = groupStart;

            while(curr != groupNext)
            {
                Node next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            groupPrev.next = kth;
            groupPrev = groupStart;
        }
        return dummy.next;
    }
}