class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // if(prerequisites.length == 0) return true;
        // if(prerequisites.length < numCourses / 2) return false;
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        Set<Integer> compl = new HashSet<>();
        Set<Integer> visit = new HashSet<>();
        for(int[] courses : prerequisites) {
            adjList.computeIfAbsent(courses[0], k -> new ArrayList<>()).add(courses[1]);
        }
        for(int[] prereq : prerequisites) {
            if(!dfs(adjList, prereq[0], compl, visit)) return false;
        }
        return true;
    }
    private boolean dfs(Map<Integer, List<Integer>> adjList, int course, Set<Integer> compl, Set<Integer> visit) {        
        if(!adjList.containsKey(course)) return true;
        if(compl.contains(course)) return true;
        if(visit.contains(course)) return false;
        visit.add(course);
        for(int preCrs : adjList.get(course)) {
            if(!dfs(adjList, preCrs, compl, visit)) return false;
        }
        compl.add(course);
        return true;
    }
}
