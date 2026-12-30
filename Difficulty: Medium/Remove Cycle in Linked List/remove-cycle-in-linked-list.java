/*
class Node
{
    int data;
    Node next;
}
*/


/*Approach: Floyd's Cycle betection with two pointer technique
tc-> O(n)
sc-> O(1)
*/

class Solution {
    public static void removeLoop(Node head) {
        if(head==null || head.next == null)
        {
            return;
        }
        Node slow= head;
        Node fast = head;
        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast)
            {
                slow = head;
                
                if(slow==fast)
                {
                    while(fast.next!=slow)
                    {
                        fast=fast.next;
                    }
                }
                else {
                    while(fast.next !=slow.next)
                    {
                        slow = slow.next;
                        fast = fast.next;
                    }
                }
                fast.next=null;
                break;
            }
        }
    }
}