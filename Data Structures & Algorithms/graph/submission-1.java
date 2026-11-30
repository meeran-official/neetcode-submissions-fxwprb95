class Graph {
    private Map<Integer, List<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int src, int dst) {
        // if(!adjList.containsKey(dst)) {
        //     adjList.put(dst, new ArrayList<>());
        // }
        adjList.computeIfAbsent(dst, k -> new ArrayList<>());
        adjList.computeIfAbsent(src, k -> new ArrayList<>()).add(dst);
    }

    public boolean removeEdge(int src, int dst) {
        if(!adjList.containsKey(src)) return false;
        if(!adjList.get(src).contains(dst)) return false;
        adjList.get(src).remove(Integer.valueOf(dst));
        return true;
    }

    private boolean bfs(int src, int dst) {
        if(adjList.get(src).contains(dst)) return true;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        while(!q.isEmpty()) {
            for(int i = q.size(); i > 0; i--) {
                List<Integer> list = adjList.get(q.poll());   
                if(list.contains(dst)) return true;
                for(int d : list) {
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
