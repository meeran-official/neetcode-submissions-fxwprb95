class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0) return true;
        if(prerequisites.length < numCourses / 2) return false;
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int[] courses : prerequisites) {
            adjList.computeIfAbsent(courses[0], k -> new ArrayList<>()).add(courses[1]);
        }
        Set<Integer> visit = new HashSet<>();
        return dfs(adjList, prerequisites[0][0], visit);
    }
    private boolean dfs(Map<Integer, List<Integer>> adjList, int course, Set<Integer> visit) {
        // if(course == -1) return true;
        if(visit.contains(course)) return false;
        visit.add(course);
        if(!adjList.containsKey(course)) return true;
        for(int preCrs : adjList.get(course)) {
            return dfs(adjList, preCrs, visit);
        }
        return true;
    }
}
