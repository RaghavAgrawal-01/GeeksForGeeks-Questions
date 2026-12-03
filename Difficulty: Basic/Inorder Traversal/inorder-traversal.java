/* A Binary Tree node

class Node {
    int data;
    Node left, right;
   Node(int item)    {
        data = item;
        left = right = null;
    }
}
*/



// class Solution {
//     // Function to return a list containing the inorder traversal of the tree.
//     ArrayList<Integer> inOrder(Node root) {
//         // Code
//         ArrayList<Integer> ans = new ArrayList();
//         solve(root, ans);
//         return ans;
//     }
//     void solve(Node root, ArrayList<Integer> ans)
//     {
//         if(root == null)
//         {
//             return;
//         }
//         solve(root.left, ans);
//         ans.add(root.data);
//         solve(root.right, ans);
//     }
// }







class Solution {
    // Function to return a list containing the inorder traversal of the tree.
    ArrayList<Integer> inOrder(Node root) {
        // Code
        ArrayList<Integer> ans = new ArrayList();
        Stack<Node> st = new Stack();
        while(root!=null)
        {
            st.push(root);
            root = root.left;
        }
        while(!st.isEmpty())
        {
            Node tmp = st.pop();
            ans.add(tmp.data);
            if(tmp.right!=null)
            {
                tmp = tmp.right;
                while(tmp!=null)
                {
                    st.push(tmp);
                    tmp= tmp.left;
                }
            }
        }
        return ans;
    }
}