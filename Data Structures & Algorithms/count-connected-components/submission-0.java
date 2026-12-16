class Solution {
    private boolean[] visited;
    private Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
    public int countComponents(int n, int[][] edges) {
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            adjacencyList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, -1);
                res++;
            }
        }

        return res;
    }

    public void dfs(int node, int parent) {
        visited[node] = true;

        for (int neighbor : adjacencyList.get(node)) {
            if (neighbor == parent || visited[neighbor]) {
                continue;
            }

            dfs(neighbor, node);
        }
    }

}
