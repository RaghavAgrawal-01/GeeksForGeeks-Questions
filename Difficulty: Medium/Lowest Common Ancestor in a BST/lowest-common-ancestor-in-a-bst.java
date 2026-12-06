/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    Node findLCA(Node root, Node n1, Node n2) {
        int lo = Math.min(n1.data, n2.data);
        int hi = Math.max(n1.data, n2.data);
        Node curr = root;
        while(curr != null) {
            if(hi < curr.data) {
                curr = curr.left;
            }
            else if(lo > curr.data) {
                curr = curr.right;
            }
            else {
                return curr;
            }
        }
        return null;
    }
}