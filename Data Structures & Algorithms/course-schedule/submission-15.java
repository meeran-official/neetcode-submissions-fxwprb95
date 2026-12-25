class Solution {
    Map<Integer, List<Integer>> adjList;
    Set<Integer> visit;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adjList = new HashMap<>();
        visit = new HashSet<>();
        for(int[] p : prerequisites) {
            adjList.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
        }
        for(int c = 0; c < numCourses; c++) {
            if(!dfs(c)) return false;
        }
        return true;
    }
    private boolean dfs(int crs) {
        if(visit.contains(crs)) return false;
        if(!adjList.containsKey(crs)) return true;
        visit.add(crs);
        for(int n : adjList.get(crs)) {
            if(!dfs(n)) return false;
        }
        visit.remove(crs);
        adjList.remove(crs);
        return true;
    }
}
