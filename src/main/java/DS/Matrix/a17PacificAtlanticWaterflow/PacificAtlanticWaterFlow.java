package DS.Matrix.a17PacificAtlanticWaterflow;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PacificAtlanticWaterFlow {

    private int[][] heights;
    private int rows, cols;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.heights = heights;
        rows = heights.length;
        cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            dfs(r, 0, pacific);          // left edge → Pacific
            dfs(r, cols - 1, atlantic);  // right edge → Atlantic
        }
        for (int c = 0; c < cols; c++) {
            dfs(0, c, pacific);          // top edge → Pacific
            dfs(rows - 1, c, atlantic);  // bottom edge → Atlantic
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(Arrays.asList(r, c));
                }
            }
        }
        return result;
    }

    // Walk uphill from an ocean: mark every cell whose water can flow down to it
    private void dfs(int r, int c, boolean[][] reached) {
        if (reached[r][c]) return;
        reached[r][c] = true;
        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) continue;
            if (heights[nr][nc] >= heights[r][c]) {   // neighbour is higher or equal → water can flow from it to here
                dfs(nr, nc, reached);
            }
        }
    }
}