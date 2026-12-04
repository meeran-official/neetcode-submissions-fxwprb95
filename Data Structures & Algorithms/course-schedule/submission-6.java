class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0) return true;
        if(prerequisites.length < numCourses / 2) return false;
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int[] courses : prerequisites) {
            adjList.computeIfAbsent(courses[0], k -> new ArrayList<>()).add(courses[1]);
        }
        Set<Integer> visit = new HashSet<>();
        boolean valid = false;
        for(int[] prereq : prerequisites) {
            // if(visit.contains(prereq[0])) continue;
            valid = dfs(adjList, prereq[0], visit);
            if(!valid) break;
        }
        return valid;
    }
    private boolean dfs(Map<Integer, List<Integer>> adjList, int course, Set<Integer> visit) {
        if(!adjList.containsKey(course)) return true;
        if(visit.contains(course)) return false;
        visit.add(course);
        boolean valid = true;
        for(int preCrs : adjList.get(course)) {
            valid = dfs(adjList, preCrs, visit);
            if(!valid) break;
        }
        return valid;
    }
}
