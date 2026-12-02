/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    // Constructor
    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public ArrayList<Integer> levelOrder(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) {
            return ans;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()) {
            Node tmp = q.poll();
            ans.add(tmp.data);
            if(tmp.left != null) {
                q.offer(tmp.left);
            }
            if(tmp.right != null) {
                q.offer(tmp.right);
            }
        }
        return ans;
    }
}