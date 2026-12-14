class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) return 0;

        int[] prev = new int[n];
        int[] curr = new int[n];
        int total = 0;

        // 1. Upright pyramids (bottom to top)
        System.arraycopy(grid[m - 1], 0, prev, 0, n);
        for (int i = m - 2; i >= 0; i--) {
            int[] row = grid[i];
            curr[0] = row[0];
            curr[n - 1] = row[n - 1];
            for (int j = 1; j < n - 1; j++) {
                if (row[j] == 1) {
                    int a = prev[j - 1];
                    int b = prev[j];
                    int c = prev[j + 1];
                    int min = (a < b ? (a < c ? a : c) : (b < c ? b : c));
                    int val = min + 1;
                    curr[j] = val;
                    total += min;
                } else {
                    curr[j] = 0;
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        // 2. Inverse pyramids (top to bottom)
        System.arraycopy(grid[0], 0, prev, 0, n);
        for (int i = 1; i < m; i++) {
            int[] row = grid[i];
            curr[0] = row[0];
            curr[n - 1] = row[n - 1];
            for (int j = 1; j < n - 1; j++) {
                if (row[j] == 1) {
                    int a = prev[j - 1];
                    int b = prev[j];
                    int c = prev[j + 1];
                    int min = (a < b ? (a < c ? a : c) : (b < c ? b : c));
                    int val = min + 1;
                    curr[j] = val;
                    total += min;
                } else {
                    curr[j] = 0;
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return total;
    }
}
