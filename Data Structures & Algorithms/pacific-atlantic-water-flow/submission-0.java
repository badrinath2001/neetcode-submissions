
//import java.util.*;

class Solution {

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        if (heights == null || heights.length == 0 ||
            heights[0].length == 0) {
            return new ArrayList<>();
        }

        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Pacific
        for (int i = 0; i < rows; i++) {
            dfs(heights, pacific, i, 0, Integer.MIN_VALUE);
        }

        for (int i = 0; i < cols; i++) {
            dfs(heights, pacific, 0, i, Integer.MIN_VALUE);
        }

        // Atlantic
        for (int i = 0; i < rows; i++) {
            dfs(heights, atlantic, i, cols - 1, Integer.MIN_VALUE);
        }

        for (int i = 0; i < cols; i++) {
            dfs(heights, atlantic, rows - 1, i, Integer.MIN_VALUE);
        }

        // Final result
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (pacific[i][j] && atlantic[i][j]) {
                    list.add(Arrays.asList(i, j));
                }
            }
        }

        return list;
    }

    private void dfs(int[][] heights, boolean[][] visited,
                     int row, int col, int prev) {

        if (row < 0 || row >= heights.length ||
            col < 0 || col >= heights[0].length ||
            visited[row][col] ||
            heights[row][col] < prev) {
            return;
        }

        visited[row][col] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {

            int nr = row + dr[i];
            int nc = col + dc[i];

            dfs(heights, visited, nr, nc, heights[row][col]);
        }
    }
}
