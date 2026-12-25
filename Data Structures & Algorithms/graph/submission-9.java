class Graph {
    Map<Integer, Set<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int src, int dst) {
        adjList.putIfAbsent(dst, new HashSet<>());
        adjList.computeIfAbsent(src, k -> new HashSet<>()).add(dst);
    }

    public boolean removeEdge(int src, int dst) {
        if(!adjList.containsKey(src)) return false;
        return adjList.get(src).remove(dst);
    }

    public boolean hasPath(int src, int dst) {
        if(!adjList.containsKey(src) || !adjList.containsKey(dst)) return false;
        return bfs(src, dst);
    }
    private boolean bfs(int src, int dst) {
        Queue<Integer> q = new ArrayDeque();
        q.offer(src);
        Set<Integer> visit = new HashSet<>();
        while(!q.isEmpty()) {
            int poll = q.poll();
            Set<Integer> list = adjList.get(poll);
            for(int v : list) {
                if(visit.contains(v)) continue;
                if(v == dst) return true;
                visit.add(v);
                q.offer(v);
            }
        }
        return false;
    }
}
