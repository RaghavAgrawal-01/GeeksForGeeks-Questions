import java.util.ArrayList;

/* Structure of a circular doubly linked list node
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
    public ArrayList<Integer> displayForwardList(Node head)
    {
        ArrayList<Integer> result = new ArrayList<>();
        if(head == null)
        {
            return result;
        }

        Node curr = head;
        do
        {
            result.add(curr.data);
            curr = curr.next;
        } while(curr != head);

        return result;
    }

    public ArrayList<Integer> displayBackwardList(Node head)
    {
        ArrayList<Integer> result = new ArrayList<>();
        if(head == null)
        {
            return result;
        }

        Node last = head.prev;
        Node curr = last;
        do
        {
            result.add(curr.data);
            curr = curr.prev;
        } while(curr != last);
        return result;
    }
}