class Graph {
    private Map<Integer, Set<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int src, int dst) {
        adjList.computeIfAbsent(src, k -> new HashSet<>()).add(dst);
        adjList.putIfAbsent(dst, new HashSet<>());
    }

    public boolean removeEdge(int src, int dst) {
        return adjList.containsKey(src) 
            && adjList.get(src).remove(dst);
    }

    private boolean bfs(int src, int dst) {
        HashSet<Integer> visit = new HashSet<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        visit.add(src);
        while(!q.isEmpty()) {
            int cur = q.poll();
            if(cur == dst) return true;
            for(int n : adjList.getOrDefault(cur, new HashSet<>())) {
                if(visit.contains(n)) continue;
                q.offer(n);
                visit.add(n);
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
