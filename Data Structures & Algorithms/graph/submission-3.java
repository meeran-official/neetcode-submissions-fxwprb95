class Graph {
    private Map<Integer, List<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int src, int dst) {
        adjList.computeIfAbsent(src, k -> new ArrayList<>()).add(dst);
        adjList.computeIfAbsent(dst, k -> new ArrayList<>());
    }

    public boolean removeEdge(int src, int dst) {
        return adjList.containsKey(src) 
            && adjList.get(src).remove(Integer.valueOf(dst));
    }

    private boolean bfs(int src, int dst) {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        while(!q.isEmpty()) {
            for(int i = q.size(); i > 0; i--) {
                for(int d : adjList.get(q.poll())) {
                    if(d == dst) return true;
                    q.offer(d);
                } 
            }
        }
        return false;
    }

    public boolean hasPath(int src, int dst) {
        if(!adjList.containsKey(src)) return false;
        if(!adjList.containsKey(dst)) return false;
        return bfs(src, dst);
    }
}
