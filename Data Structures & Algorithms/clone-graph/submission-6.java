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
    Map<Node, Node> visit;
    public Node cloneGraph(Node node) {
        visit = new HashMap<>();
        return dfs(node);
    }
    private Node dfs(Node node) {
        if (node == null) return null;
        Node clone = new Node(node.val, new ArrayList<>());
        visit.put(node, clone);
        for(Node n : node.neighbors) {
            Node cn;
            if(visit.containsKey(n)) {
                cn = visit.get(n);
            } else {
                cn = dfs(n);
            }
            clone.neighbors.add(cn);
        }
        return clone;
    }
}