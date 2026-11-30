class Solution {
    private int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length, m = heights[0].length;

        boolean[][] pacific = new boolean[n][m], atlantic = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            dfs(i, 0, pacific, heights);
            dfs(i, m - 1, atlantic, heights);
        }

        for (int j = 0; j < m; j++) {
            dfs(0, j, pacific, heights);
            dfs(n - 1, j, atlantic, heights);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    res.add(Arrays.asList(i, j));
                }
            }
        }

        return res;
    }

    private void dfs(int i, int j, boolean[][] ocean, int[][] heights) {
        ocean[i][j] = true;
        for (int[] d : directions) {
            int ni = i + d[0], nj = j + d[1];
            if (ni >= 0 && ni < heights.length && nj >= 0 && nj < heights[0].length && !ocean[ni][nj] && heights[ni][nj] >= heights[i][j]) {
                dfs(ni, nj, ocean, heights);
            }
        }
    }
}
