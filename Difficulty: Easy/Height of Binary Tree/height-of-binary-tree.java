/*
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}
 */

class Solution {
    int height(Node node) {
        // code here
        if(node==null)
        {
            return -1;
        }
        return Math.max(height(node.left), height(node.right))+1;
    }
}