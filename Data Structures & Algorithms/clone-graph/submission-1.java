/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Queue<Node> q = new ArrayDeque<>();
        Map<Node, Node> visit = new HashMap<>();
        q.offer(node);
        Node head = new Node(node.val);
        visit.put(node, head);        
        while(!q.isEmpty()) {
            Node poll = q.poll();
            Node cur = visit.get(poll);
            for(Node n : poll.neighbors) {
                Node clone;
                if(!visit.containsKey(n)) {
                    clone = new Node(n.val);
                    q.offer(n);
                    visit.put(n, clone);   
                } else {
                    clone = visit.get(n);
                }                    
                cur.neighbors.add(clone);
            }
        }
        return head;
    }
}