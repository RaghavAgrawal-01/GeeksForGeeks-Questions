/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution
{
    public Node removeDuplicates(Node head)
    {
        if(head == null)
        {
            return null;
        }

        HashSet<Integer> seen = new HashSet<>();
        seen.add(head.data);

        Node prev = head;
        Node curr = head.next;

        while(curr != null)
        {
            if(seen.contains(curr.data))
            {
                prev.next = curr.next;
            }
            else
            {
                seen.add(curr.data);
                prev = curr;
            }
            curr = prev.next;
        }
        return head;
    }
}