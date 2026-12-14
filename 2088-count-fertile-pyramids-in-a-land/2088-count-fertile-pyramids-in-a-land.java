class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] grid1 = new int[m][n];
        int[][] grid2 = new int[m][n];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid1[i][j] = grid[i][j];
                grid2[i][j] = grid[i][j];
            }
        }
        
        int count = 0;
        

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid1[i][j] == 1) {
                    int a = grid1[i - 1][j - 1];
                    int b = grid1[i - 1][j + 1];
                    int c = grid1[i - 1][j];
                    grid1[i][j] = 1 + Math.min(a, Math.min(b, c));
                    count += grid1[i][j] - 1;
                }
            }
        }
        

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid2[i][j] == 1) {
                    int a = grid2[i + 1][j - 1];
                    int b = grid2[i + 1][j + 1];
                    int c = grid2[i + 1][j];
                    grid2[i][j] = 1 + Math.min(a, Math.min(b, c));
                    count += grid2[i][j] - 1;
                }
            }
        }
        
        return count;
    }
}
