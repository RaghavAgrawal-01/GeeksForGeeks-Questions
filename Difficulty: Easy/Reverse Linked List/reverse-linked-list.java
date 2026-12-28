// function Template for Java

/* linked list node class:

class Node {
    int data;
    Node next;
    Node(int value) {
        this.value = value;
    }
}

*/

class Solution {
    Node reverseList(Node head) {
        Node nxt=null, prev=null, cur=head;
        while(cur !=null)
        {
            nxt=cur.next;
            cur.next= prev;
            prev=cur;
            cur=nxt;
        }
        return prev;
    }
}