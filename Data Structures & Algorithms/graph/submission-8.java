class Graph {
    Map<Integer, Integer> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int src, int dst) {
        adjList.putIfAbsent(dst, null);
        adjList.put(src, dst);
    }

    public boolean removeEdge(int src, int dst) {
        if(!adjList.containsKey(src) || !adjList.containsKey(dst)) return false;
        adjList.put(src, null);
        return true;
    }

    public boolean hasPath(int src, int dst) {
        if(!adjList.containsKey(src) || !adjList.containsKey(dst)) return false;
        while(adjList.get(src) != null) {
            int val = adjList.get(src);
            if(val == dst) return true;
            src = val;
        }
        return false;
    }
}
