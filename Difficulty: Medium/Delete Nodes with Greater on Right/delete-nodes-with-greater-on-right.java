/* Structure of linked list node
class Node {

    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution
{
    Node compute(Node head)
    {
        if(head == null || head.next == null)
        {
            return head;
        }
        head = reverse(head);
        Node maxNode = head;
        Node curr = head.next;
        while(curr != null)
        {
            if(curr.data >= maxNode.data)
            {
                maxNode.next = curr;
                maxNode = curr;
            }
            curr = curr.next;
        }
        maxNode.next = null;
        return reverse(head);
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
}