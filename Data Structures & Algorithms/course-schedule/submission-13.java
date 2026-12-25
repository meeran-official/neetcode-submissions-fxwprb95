class Solution {
    Map<Integer, List<Integer>> adjList;
    Map<Integer, Boolean> visit;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adjList = new HashMap<>();
        visit = new HashMap<>();
        for(int[] p : prerequisites) {
            adjList.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
        }
        for(int c = 0; c < numCourses; c++) {
            if(!adjList.containsKey(c)) continue;
            if(!dfs(c)) return false;
        }
        return true;
    }
    private boolean dfs(int crs) {
        if(visit.containsKey(crs)) return visit.get(crs);
        // if(!adjList.containsKey(crs)) {
        //     visit.put(crs, true);
        //     return true;
        // }     
        if(adjList.containsKey(crs)) {
            visit.put(crs, false);
            for(int n : adjList.get(crs)) {
                if(!dfs(n)) return false;
            }
        }
        visit.put(crs, true);
        return true;
    }
}
