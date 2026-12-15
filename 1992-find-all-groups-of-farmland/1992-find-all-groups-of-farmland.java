class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>(); // each entry: [r1, c1, r2, c2]

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Top-left corner: farmland with no farmland above or to the left
                if (land[i][j] == 1
                        && (i == 0 || land[i - 1][j] == 0)
                        && (j == 0 || land[i][j - 1] == 0)) {
                    int r = i;
                    int c = j;

                    // Extend down to find the bottom row
                    while (r + 1 < m && land[r + 1][j] == 1) {
                        r++;
                    }

                    // Extend right to find the rightmost column
                    while (c + 1 < n && land[i][c + 1] == 1) {
                        c++;
                    }

                    groups.add(new int[]{i, j, r, c});
                }
            }
        }

        return groups.toArray(new int[0][]);
    }
}