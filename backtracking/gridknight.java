public class gridknight {
    private boolean helper(int row, int col, int[][] grid, int num) {
        int n = grid.length;

        // Every cell has been visited in the required numbered order.
        if (num == n * n - 1) {
            return true;
        }

        int[][] moves = {
            {-2, -1}, {-2, 1},
            {-1, 2}, {1, 2},
            {2, -1}, {2, 1},
            {1, -2}, {-1, -2}
        };

        for (int[] move : moves) {
            int nextRow = row + move[0];
            int nextCol = col + move[1];
            if (
                nextRow >= 0 && nextRow < n
                && nextCol >= 0 && nextCol < n
                && grid[nextRow][nextCol] == num + 1
                && helper(nextRow, nextCol, grid, num + 1)
            ) {
                return true;
            }
        }

        return false;
    }

    public boolean checkValidGrid(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null || grid[0].length != grid.length) {
            return false;
        }
        for (int[] row : grid) {
            if (row == null || row.length != grid.length) {
                return false;
            }
        }
        return grid[0][0] == 0 && helper(0, 0, grid, 0);
    }
}
