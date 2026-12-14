class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;

        // Scan bottom-up for normal pyramids, top-down for inverse pyramids
        return count(grid, m - 1, -1) + count(grid, 0, 1);
    }

    // Counts pyramids whose base-to-apex direction follows the given row step
    private int count(int[][] grid, int startRow, int step) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[] prev = new int[n + 2]; // max height per column in the previous row, padded with barren borders

        for (int i = startRow; i >= 0 && i < m; i += step) {
            int[] curr = new int[n + 2];

            for (int j = 1; j <= n; j++) {
                if (grid[i][j - 1] == 0) {
                    continue;
                }

                // A taller pyramid needs all three cells beneath the apex to support it
                curr[j] = Math.min(prev[j], Math.min(prev[j - 1], prev[j + 1])) + 1;
                total += curr[j] - 1; // heights 2..curr[j] are valid plots
            }

            prev = curr;
        }

        return total;
    }
}