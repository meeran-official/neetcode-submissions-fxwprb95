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
                if(!visit.containsKey(n)) {
                    Node newNode = new Node(n.val);
                    cur.neighbors.add(newNode);
                    q.offer(n);
                    visit.put(n, newNode);   
                } else
                    cur.neighbors.add(visit.get(n));
            }
        }
        return head;
    }
}