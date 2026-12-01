
class Solution {

    int[][] dp;
    int m, n;

    int[][] directions = {
        {-1, 0},  // Up
        {1, 0},   // Down
        {0, -1},  // Left
        {0, 1}    // Right
    };

    public int longestIncreasingPath(int[][] matrix) {

        m = matrix.length;
        n = matrix[0].length;

        dp = new int[m][n];

        int answer = 0;

        // Try every cell as a starting point
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                answer = Math.max(answer, dfs(matrix, i, j));
            }
        }

        return answer;
    }

    private int dfs(int[][] matrix, int row, int col) {

        // Already calculated
        if (dp[row][col] != 0) {
            return dp[row][col];
        }

        // Path containing only the current cell
        int maxLength = 1;

        // Explore four directions
        for (int[] dir : directions) {

            int newRow = row + dir[0];
            int newCol = col + dir[1];

            // Check boundaries and increasing condition
            if (newRow >= 0 && newRow < m &&
                newCol >= 0 && newCol < n &&
                matrix[newRow][newCol] > matrix[row][col]) {

                int length = 1 + dfs(matrix, newRow, newCol);

                maxLength = Math.max(maxLength, length);
            }
        }

        // Store the calculated answer
        dp[row][col] = maxLength;

        return maxLength;
    }
}
