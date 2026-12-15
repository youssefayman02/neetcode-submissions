class Solution {
    private boolean[] visited;
    public boolean validTree(int n, int[][] edges) {
       if (edges.length != n - 1) {
            return false;
        }

        Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            adjacencyList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        if (!dfs(0, -1, adjacencyList)) {
            return false;
        }

        for (boolean nodeVisited : visited) {
            if (!nodeVisited) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int node, int parent, Map<Integer, List<Integer>> adjacencyList) {
        visited[node] = true;

        for (int neighbor : adjacencyList.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (visited[neighbor]) {
                return false;
            }

            if (!dfs(neighbor, node, adjacencyList)) {
                return false;
            }
        }

        return true;
    }
}
