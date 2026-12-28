class Solution {
    public Node rotate(Node head, int k) {
        int length = 1;
        Node temp=head;
        while(temp.next != null)
        {
            length++;
            temp = temp.next;
        }
        k=k % length;
        if(k==0)
        {
            return head;
        }
        temp.next = head;
        temp = head;
        for(int i=1; i<k ; i++)
        {
            temp = temp.next;
        }
        head = temp.next;
        temp.next= null;
        return head;
    }
}