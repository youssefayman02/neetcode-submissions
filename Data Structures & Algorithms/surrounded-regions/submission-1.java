class Solution {
    private int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;

        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            dfs(i, 0, visited, board);
            dfs(i, n - 1, visited, board);
        }

        for (int j = 0; j < n; j++) {
            dfs(0, j, visited, board);
            dfs(m - 1, j, visited, board);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && !visited[i][j]) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void dfs(int i, int j, boolean[][] visited, char[][] board) {
        if (board[i][j] == 'X') return;
        visited[i][j] = true;

        for (int[] d : directions) {
            int di = i + d[0], dj = j + d[1];

            if (di >= 0 && di < board.length && dj >= 0 && dj < board[0].length && !visited[di][dj] && board[di][dj] == 'O') {
                dfs(di, dj, visited, board);
            }
        }
    }
}
