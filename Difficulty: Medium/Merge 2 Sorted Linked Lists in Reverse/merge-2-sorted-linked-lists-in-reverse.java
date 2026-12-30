/* Structure of a linked list Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
};*/



class Solution
{
    public Node mergeResult(Node head1, Node head2)
    {
        Node result = null;

        while(head1 != null && head2 != null)
        {
            Node curr;
            if(head1.data <= head2.data)
            {
                curr = head1;
                head1 = head1.next;
            }
            else
            {
                curr = head2;
                head2 = head2.next;
            }

            curr.next = result;
            result = curr;
        }

        while(head1 != null)
        {
            Node next = head1.next;
            head1.next = result;
            result = head1;
            head1 = next;
        }

        while(head2 != null)
        {
            Node next = head2.next;
            head2.next = result;
            result = head2;
            head2 = next;
        }

        return result;
    }
}