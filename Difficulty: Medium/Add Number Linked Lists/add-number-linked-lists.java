/*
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
    public Node addTwoLists(Node head1, Node head2)
    {
        Node h1 = reverse(head1);
        Node h2 = reverse(head2);
        Node dummy = new Node(0);
        Node tail = dummy;
        int carry = 0;
        while(h1 != null || h2 != null || carry != 0)
        {
            int sum = carry;
            if(h1 != null)
            {
                sum += h1.data;
                h1 = h1.next;
            }
            if(h2 != null)
            {
                sum += h2.data;
                h2 = h2.next;
            }

            tail.next = new Node(sum % 10);
            tail = tail.next;
            carry = sum / 10;
        }

        Node res = reverse(dummy.next);

        while(res != null && res.next != null && res.data == 0)
        {
            res = res.next;
        }
        return res;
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