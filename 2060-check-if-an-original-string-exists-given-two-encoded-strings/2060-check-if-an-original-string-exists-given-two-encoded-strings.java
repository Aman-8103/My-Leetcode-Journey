class Solution {
    private static final int OFFSET = 1000;
    private char[] a;
    private char[] b;
    private int n;
    private int m;
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.a = s1.toCharArray();
        this.b = s2.toCharArray();
        this.n = a.length;
        this.m = b.length;
        this.visited = new boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (visited[i][j][diff + OFFSET]) {
            return false;
        }
        visited[i][j][diff + OFFSET] = true;

        if (i < n && a[i] <= '9') {
            int num = 0;
            for (int k = i; k < n && a[k] <= '9'; k++) {
                num = num * 10 + (a[k] - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
            return false;
        }

        if (j < m && b[j] <= '9') {
            int num = 0;
            for (int k = j; k < m && b[k] <= '9'; k++) {
                num = num * 10 + (b[k] - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
            return false;
        }

        if (diff > 0) {
            return j < m && dfs(i, j + 1, diff - 1);
        }
        if (diff < 0) {
            return i < n && dfs(i + 1, j, diff + 1);
        }
        return i < n && j < m && a[i] == b[j] && dfs(i + 1, j + 1, 0);
    }
}
