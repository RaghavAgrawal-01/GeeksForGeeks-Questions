/* Linked List Node Structure
class Node {
    public int data;
    public Node next;

    public Node(int x) {
        data = x;
        next = null;
    }

}*/



class Solution
{
    public Node makeUnion(Node head1, Node head2)
    {
        HashSet<Integer> seen = new HashSet<>();
        Node dummy = new Node(0);
        Node tail = dummy;

        Node curr = head1;
        while(curr != null)
        {
            if(seen.add(curr.data))
            {
                tail.next = new Node(curr.data);
                tail = tail.next;
            }
            curr = curr.next;
        }

        curr = head2;
        while(curr != null)
        {
            if(seen.add(curr.data))
            {
                tail.next = new Node(curr.data);
                tail = tail.next;
            }
            curr = curr.next;
        }
        return dummy.next;
    }
}