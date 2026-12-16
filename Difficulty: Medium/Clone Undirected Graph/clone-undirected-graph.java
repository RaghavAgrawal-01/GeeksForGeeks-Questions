/*
    class Node{
        int val;
        ArrayList<Node> neighbors;
        public Node(){
            val = 0;
            neighbors = new ArrayList<>();
        }

        public Node(int val){
            this.val = val;
            neighbors = new ArrayList<>();
        }

        public Node(int val, ArrayList<Node> neighbors){
            this.val = val;
            this.neighbors = neighbors;
        }
    }
*/
class Solution{
    public Node cloneGraph(Node node){
        if(node == null){
            return null;
        }

        HashMap<Node, Node> clones = new HashMap<>();
        ArrayDeque<Node> q = new ArrayDeque<>();

        Node startClone = new Node(node.val);
        clones.put(node, startClone);
        q.offer(node);

        while(!q.isEmpty())
        {
            Node cur = q.poll();
            Node curClone = clones.get(cur);

            for(Node nxt : cur.neighbors)
            {
                if(!clones.containsKey(nxt))
                {
                    clones.put(nxt, new Node(nxt.val));
                    q.offer(nxt);
                }
                curClone.neighbors.add(clones.get(nxt));
            }
        }

        return startClone;
    }
}