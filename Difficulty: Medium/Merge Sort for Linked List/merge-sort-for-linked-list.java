/* Structure of a Linked List node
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
    public Node mergeSort(Node head)
    {
        if(head == null || head.next == null)
        {
            return head;
        }

        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node rightHead = slow.next;
        slow.next = null;

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        return merge(left, right);
    }

    private Node merge(Node l1, Node l2)
    {
        Node dummy = new Node(-1);
        Node tail = dummy;

        while(l1 != null && l2 != null)
        {
            if(l1.data <= l2.data)
            {
                tail.next = l1;
                l1 = l1.next;
            }
            else
            {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }

        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}