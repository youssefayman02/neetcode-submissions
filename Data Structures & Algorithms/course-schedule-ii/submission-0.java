class Solution {

    private final Map<Integer, List<Integer>> preMap = new HashMap<>();
    private final Set<Integer> visiting = new HashSet<>();
    private final List<Integer> order = new ArrayList<>();
    private boolean[] visited;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        visited = new boolean[numCourses];
        for (int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }

        for (int[] prereq : prerequisites) {
            preMap.get(prereq[0]).add(prereq[1]);
        }

        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c)) return new int[0];
        }

        int[] res = new int[order.size()];
        for (int i = 0; i < res.length; i++) res[i] = order.get(i);

        return res; 
    }

    private boolean dfs(int course) {
        if (visiting.contains(course)) return false;
        if (preMap.get(course).size() == 0) {
            if (!visited[course]) {
                order.add(course);
                visited[course] = true;
            }
            return true;
        }

        visiting.add(course);
        List<Integer> prereq = preMap.get(course);
        for (int c : prereq) {
            if (!dfs(c)) return false;
        }

        preMap.put(course, new ArrayList<>());
        visiting.remove(course);
        if (!visited[course]) {
            order.add(course);
            visited[course] = true;
        }
        return true;
    }
}
