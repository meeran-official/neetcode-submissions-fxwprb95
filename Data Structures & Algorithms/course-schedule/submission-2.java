class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length < numCourses / 2) return false;
        if(prerequisites.length == 0) return true;
        Map<Integer, Integer> adjList = new HashMap<>();
        for(int[] courses : prerequisites) {
            adjList.put(courses[0], courses[1]);
        }
        Set<Integer> visit = new HashSet<>();
        return dfs(adjList, prerequisites[0][0], visit);
    }
    private boolean dfs(Map<Integer, Integer> adjList, int course, Set<Integer> visit) {
        if(course == -1) return true;
        if(visit.contains(course)) return false;
        visit.add(course);
        int preCourse = adjList.getOrDefault(course, -1);
        return dfs(adjList, preCourse, visit);
    }
}
