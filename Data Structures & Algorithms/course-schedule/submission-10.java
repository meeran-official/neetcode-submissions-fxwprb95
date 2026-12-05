class Solution {
    Set<Integer> visit = new HashSet<>();
    Map<Integer, List<Integer>> adjList = new HashMap<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int[] courses : prerequisites)
            adjList.computeIfAbsent(courses[0], k -> new ArrayList<>()).add(courses[1]);
        for(int[] courses : prerequisites)
            if(!dfs(courses[0])) return false;
        return true;
    }
    private boolean dfs(int crs) {        
        if(!adjList.containsKey(crs)) return true;
        if(visit.contains(crs)) return false;
        visit.add(crs);
        for(int preCrs : adjList.get(crs))
            if(!dfs(preCrs)) return false;
        visit.remove(crs);
        adjList.remove(crs);
        return true;
    }
}
