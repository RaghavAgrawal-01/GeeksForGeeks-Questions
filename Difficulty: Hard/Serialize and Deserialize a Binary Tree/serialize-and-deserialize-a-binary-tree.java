/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> serialize(Node root) {
        ArrayList<Integer> res = new ArrayList<>();
        if(root == null) {
            return res;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()) {
            Node curr = q.poll();
            if(curr == null) {
                res.add(-1);
            }
            else {
                res.add(curr.data);
                q.offer(curr.left);
                q.offer(curr.right);
            }
        }
        return res;
    }

    public Node deSerialize(ArrayList<Integer> arr) {
        if(arr == null || arr.isEmpty() || arr.get(0) == -1) {
            return null;
        }
        Node root = new Node(arr.get(0));
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        int i = 1;
        int n = arr.size();
        while(!q.isEmpty() && i < n) {
            Node curr = q.poll();
            if(i < n) {
                if(arr.get(i) != -1) {
                    curr.left = new Node(arr.get(i));
                    q.offer(curr.left);
                }
                i++;
            }
            if(i < n) {
                if(arr.get(i) != -1) {
                    curr.right = new Node(arr.get(i));
                    q.offer(curr.right);
                }
                i++;
            }
        }
        return root;
    }
}